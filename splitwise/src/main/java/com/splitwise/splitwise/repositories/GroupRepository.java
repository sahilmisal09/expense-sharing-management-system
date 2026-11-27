package com.splitwise.splitwise.repositories;


import com.splitwise.splitwise.entites.ExpenseGroup;
import com.splitwise.splitwise.entites.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface GroupRepository extends JpaRepository<ExpenseGroup,String> {

    @Query(
            """
                SELECT g FROM ExpenseGroup g
                LEFT JOIN FETCH g.users u
                WHERE g.id = :groupId
            """
    )
    Optional<ExpenseGroup>findByIdWithMembers(String groupId);
    boolean existsByIdAndUsersContaining(String groupId, User user);
}
