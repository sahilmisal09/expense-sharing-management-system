package com.splitwise.splitwise.services.impl;
import com.splitwise.splitwise.dtos.AddMembersRequest;
import com.splitwise.splitwise.dtos.request.CreateGroupRequest;
import com.splitwise.splitwise.entites.ExpenseGroup;
import com.splitwise.splitwise.entites.User;
import com.splitwise.splitwise.exceptions.ResourceDoesNotExistException;
import com.splitwise.splitwise.exceptions.UserNotAuthenticatedException;
import com.splitwise.splitwise.repositories.ExpenseRepository;
import com.splitwise.splitwise.repositories.GroupRepository;
import com.splitwise.splitwise.repositories.UserRepository;
import com.splitwise.splitwise.repositories.projections.GroupSummaryProjection;
import com.splitwise.splitwise.services.GroupService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import com.splitwise.splitwise.exceptions.InValidAccessExpection;
@RequiredArgsConstructor
@Service
public class GorupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;

    @Override
    public ExpenseGroup createGroup(CreateGroupRequest request, String userId) {
        final User user = userRepository.findById(userId).orElseThrow(() -> new ResourceDoesNotExistException("User with id " + userId + " does not exists"));
        ExpenseGroup expenseGroup = ExpenseGroup.builder()
                .groupName(request.name())
                .description(request.description())
                .build();
        expenseGroup.addUser(user);

        return groupRepository.save(expenseGroup);

    }

    @Override
    @Transactional
    public List<User> addMembers(String userId, String groupId, AddMembersRequest addMembersRequest) {
        //checking if the user exist or not
        User currentUser = userRepository.findById(userId).orElseThrow(() -> new UserNotAuthenticatedException("User not exist with id" + userId));
        //checking if the group exist or not
        ExpenseGroup expenseGroup = groupRepository.findByIdWithMembers(groupId).orElseThrow(() -> new ResourceDoesNotExistException("Group with id " + groupId + " not exist"));

        //checking if the user who is adding the member in this group is a part of the group or not
        if (expenseGroup.getUsers().stream().noneMatch(u -> u.getId().equals(currentUser.getId()))) {
            throw new ResourceDoesNotExistException(
                    "User with this id " + userId + " does not exist in this group"
            );
        }

        //creating list for response
        List<User> addedMember = new ArrayList<>();
        List<User> userByEmails = userRepository.findByEmailIn(addMembersRequest.userEmails());

        for (User user : userByEmails) {
            expenseGroup.addUser(user);
            addedMember.add(user);
        }
        groupRepository.save(expenseGroup);
        return addedMember;
    }

    @Override
    public List<GroupSummaryProjection> groupSummaryProjectionForUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceDoesNotExistException("User not exist with id" + userId));
        return expenseRepository.getGroupsSummaryForUser(userId);

    }
}