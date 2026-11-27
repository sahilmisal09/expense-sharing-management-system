package com.splitwise.splitwise.entites;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Builder
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "expenses")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "description",nullable = false)
    private String description;

    @Column(name = "amount",nullable = false)
    private BigInteger amount;

    @ManyToOne(optional = false,fetch =FetchType.LAZY)
    @JoinColumn(name = "group_id",nullable = false)
    private ExpenseGroup group;

    @ManyToOne(optional = false)
    @JoinColumn(name = "paid_by_user_id",nullable = false)
    private User paidBy;

    @OneToMany(mappedBy = "expense",cascade = CascadeType.ALL,orphanRemoval = true)
    @Builder.Default
    private Set<ExpenseSplit>splits = new HashSet<>();

    @Column(name = "created_at",nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at",nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
