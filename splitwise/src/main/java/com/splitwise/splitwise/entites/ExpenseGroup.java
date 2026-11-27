package com.splitwise.splitwise.entites;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "expense_groups")
@Builder
public class ExpenseGroup{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "group_name",nullable = false, length = 100)
    private String groupName;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "group",orphanRemoval = true,cascade = CascadeType.ALL)
    @Builder.Default
    private Set<Expense> expenses = new HashSet<>();

    @Column(name = "created_at",nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at",nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ManyToMany(mappedBy = "groups")
    @Builder.Default
    private Set<User> users = new HashSet<>();

    public void addUser(User user){
        this.users.add(user);
        user.getGroups().add(this);
    }
    public void removeGroup(User user){
        if(this.users.contains(user)){
            this.users.remove(user);
            user.getGroups().remove(this);
        }
    }
}
