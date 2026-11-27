package com.splitwise.splitwise.controllers;
import com.splitwise.splitwise.repositories.projections.*;
import com.splitwise.splitwise.dtos.*;
import com.splitwise.splitwise.dtos.AddMembersRequest;
import com.splitwise.splitwise.dtos.AddMembersRequest;
import com.splitwise.splitwise.dtos.AddMembersResponse;
import com.splitwise.splitwise.dtos.request.CreateGroupRequest;
import com.splitwise.splitwise.dtos.response.CreateGroupResponse;
import com.splitwise.splitwise.entites.ExpenseGroup;
import com.splitwise.splitwise.entites.User;
import com.splitwise.splitwise.payloads.ApiResponse;
import com.splitwise.splitwise.services.GroupService;
import com.splitwise.splitwise.utilities.AmountConversion;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/groups")
public class GroupController {
    private final GroupService groupService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CreateGroupResponse>> createNewGroup(
            @RequestHeader("X-User-Id") String userid,
            @RequestBody @Valid CreateGroupRequest request){
        ExpenseGroup group = groupService.createGroup(request, userid);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Group created",new CreateGroupResponse(group.getId(), group.getGroupName(), group.getDescription())));
    }
    @PostMapping("/{groupId}/members")
    public ResponseEntity<ApiResponse<List<AddMembersResponse>>>addMembers(
                @RequestHeader("X-User-Id") String userId,
                @PathVariable String groupId,
                @RequestBody @Valid AddMembersRequest addMembersRequest){

        final List<User> addedUsers = groupService.addMembers(userId, groupId, addMembersRequest);
        final List<AddMembersResponse> list = addedUsers.stream().map((user) ->
                new AddMembersResponse(user.getId(), user.getName(), user.getEmail())
        ).toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Successfully added",list));

    }
    //    list down groups
    @GetMapping()
    public ResponseEntity<ApiResponse<List<GroupSummaryResponse>>>getGroupDetails(
        @RequestHeader("X-User-Id") String userId)
    {
        List<GroupSummaryProjection> groupSummary = groupService.groupSummaryProjectionForUser(userId);

        List<GroupSummaryResponse> groupSummaryResponses = groupSummary.stream()
                .map(groupSummaryProjection -> {
                    BigInteger totalPaid = groupSummaryProjection.getTotalPaid();
                    BigInteger totalOwed = groupSummaryProjection.getTotalOwed();
                    BigInteger totalBalance = totalOwed.subtract(totalPaid);
                    String balanceType = totalBalance.compareTo(BigInteger.ZERO) > 0 ? "Owed" : "Paid";
                    BigDecimal balanceInRupees = AmountConversion.covertToRupees(totalBalance);

                    return new GroupSummaryResponse(
                            groupSummaryProjection.getGroupId(),
                            groupSummaryProjection.getGroupName(),
                            groupSummaryProjection.getGroupDescription(),
                            balanceInRupees,
                            balanceType
                    );
                })
                .toList();
        return ResponseEntity.ok(ApiResponse.success("Group Details Fetched",groupSummaryResponses));
    }

}
