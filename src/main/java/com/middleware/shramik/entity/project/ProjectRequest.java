package com.middleware.shramik.entity.project;

import com.middleware.shramik.entity.*;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_requests")
@Data
public class ProjectRequest extends BaseEntity {

    // BusinessOwner → Contractor → BusinessOwner

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User businessOwner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_id", nullable = false)
    private ContractorProfile contractor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestDirection direction; // OWNER_TO_CONTRACTOR / CONTRACTOR_TO_OWNER

    @Column(length = 1000)
    private String message;

    private Integer proposedBudget;

    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.PENDING;

    private LocalDateTime respondedAt;
}
