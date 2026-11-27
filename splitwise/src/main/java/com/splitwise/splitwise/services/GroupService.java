package com.splitwise.splitwise.services;
import com.splitwise.splitwise.entites.User;
import com.splitwise.splitwise.dtos.AddMembersRequest;
import com.splitwise.splitwise.dtos.request.CreateGroupRequest;
import com.splitwise.splitwise.entites.ExpenseGroup;
import com.splitwise.splitwise.repositories.projections.GroupSummaryProjection;
import jakarta.validation.Valid;
import java.util.List;

public interface GroupService {
    ExpenseGroup createGroup(CreateGroupRequest createGroupRequest, String userId);

    List<User> addMembers(String userId, String groupId, @Valid AddMembersRequest addMembersRequest);

    List<GroupSummaryProjection> groupSummaryProjectionForUser(String userId);
}
