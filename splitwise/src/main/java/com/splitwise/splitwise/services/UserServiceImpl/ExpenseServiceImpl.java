package com.splitwise.splitwise.services.UserServiceImpl;

import com.splitwise.splitwise.dtos.CreateExpenseRequest;
import com.splitwise.splitwise.entites.Expense;
import com.splitwise.splitwise.entites.ExpenseGroup;
import com.splitwise.splitwise.entites.ExpenseSplit;
import com.splitwise.splitwise.entites.User;
import com.splitwise.splitwise.exceptions.InValidAccessExpection;
import com.splitwise.splitwise.exceptions.ResourceDoesNotExistException;
import com.splitwise.splitwise.repositories.ExpenseRepository;
import com.splitwise.splitwise.repositories.GroupRepository;
import com.splitwise.splitwise.repositories.UserRepository;
import com.splitwise.splitwise.services.ExpenseService;
import com.splitwise.splitwise.utilities.AmountConversion;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    @Override
    @Transactional
    public Expense createExpense(String userId, String groupId, CreateExpenseRequest createExpenseRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceDoesNotExistException("User with id: '" + userId + "', not found !"));

        ExpenseGroup group = groupRepository.findByIdWithMembers(groupId)
                .orElseThrow(() -> new ResourceDoesNotExistException("Group with id: '" + groupId + "', not found !"));

        if (!groupRepository.existsByIdAndUsersContaining(groupId, user))
            throw new InValidAccessExpection("User with id: '" + userId + "', is not a member of this group !");
        BigInteger amount = AmountConversion.covertToPaisa(createExpenseRequest.amountInRupee());
        Expense expense = Expense.builder()
                .amount(amount)
                .description(createExpenseRequest.description())
                .group(group)
                .paidBy(user)
                .build();

        final Expense savedExpense = expenseRepository.save(expense);
        splitAmountEqually(expense,amount,group);
        return expense;
    }
    private void splitAmountEqually(Expense expense, BigInteger amount, ExpenseGroup expenseGroup){
        Set<User> groupMember = expenseGroup.getUsers();
        final BigInteger[] splits = amount.divideAndRemainder(BigInteger.valueOf(expenseGroup.getUsers().size()));
        BigInteger share = splits[0];
        BigInteger remainder = splits[1];

        List<ExpenseSplit> expenseSplit = new ArrayList<>();
        for(User member : groupMember){
            BigInteger shareAmount = share;
            if(remainder.signum() > 0) {
                remainder = remainder.subtract(BigInteger.ONE);
                shareAmount = shareAmount.add(BigInteger.ONE);
            }
            expenseSplit.add(
                ExpenseSplit.builder()
                        .expense(expense)
                        .user(member)
                        .amount(shareAmount)
                        .build()
                );

        }
        expense.getSplits().addAll(expenseSplit);
        expenseRepository.save(expense);
    }

}
