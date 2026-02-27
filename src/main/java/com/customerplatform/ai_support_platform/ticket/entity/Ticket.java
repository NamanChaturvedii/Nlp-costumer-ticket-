package com.customerplatform.ai_support_platform.ticket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false)
    private String intent;

    @Column(nullable = false)
    private String priority; // low to high

    @Column(nullable = false)
    private boolean highPriorityAlert;

    @Column(nullable = false)
    private String status; // open to closed

    @Column(nullable = false)
    private Long createdBy; // userid

    private Long assignedTo; // adminid

    @Column(name = "alertsent", nullable = false)
    private boolean alertSent;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = "OPEN";
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
