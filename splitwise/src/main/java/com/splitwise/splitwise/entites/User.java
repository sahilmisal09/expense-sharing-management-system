package com.splitwise.splitwise.entites;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "name",nullable = false,length = 100)
    private String name;

    @Column(name = "email",unique = true,length = 100,nullable = false)
    private String email;

    @Column(name = "password")
    private String password;

    @OneToMany(mappedBy = "paidBy",orphanRemoval = true)
    private Set<Expense>expenses;

    @Column(name = "created_at",nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at",nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ManyToMany
    @JoinTable(name = "group_members",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "group_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "group_id"})
    )
    @Builder.Default
    private Set<ExpenseGroup> groups = new HashSet<>();

    public void addGroup(ExpenseGroup expenseGroup){
        this.groups.add(expenseGroup);
        expenseGroup.getUsers().add(this);
    }
    public void removeGroup(ExpenseGroup expenseGroup){
        if(this.groups.contains(expenseGroup)){
            this.groups.remove(expenseGroup);
            expenseGroup.getUsers().remove(this);
        }
    }
}
