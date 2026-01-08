package com.middleware.shramik.entity.worker;

import com.middleware.shramik.entity.*;
import com.middleware.shramik.entity.project.Project;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "worker_requests")
@Data
public class WorkerRequest extends BaseEntity { // a request about a worker


    // contractor ↔ worker
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_id", nullable = false)
    private ContractorProfile contractor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id", nullable = false)
    private WorkerProfile worker; // which worker this particular request is for

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skills skill;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestDirection direction; // CONTRACTOR_TO_WORKER / WORKER_TO_CONTRACTOR

    private Integer dailyWageOffered;
    private LocalDate startDate;
    private LocalDate endDate;

    private String workingHours;

    @Enumerated(EnumType.STRING)
    private RequestStatus status=RequestStatus.PENDING;

    private LocalDateTime respondedAt;

}
