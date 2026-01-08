package com.middleware.shramik.entity.project;

import com.middleware.shramik.entity.BaseEntity;
import com.middleware.shramik.entity.ContractorProfile;
import com.middleware.shramik.entity.Skills;
import com.middleware.shramik.entity.worker.WorkerProfile;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "project_assignments")
public class ProjectAssignment extends BaseEntity {

    // Actual confirmed allocation of contractor and workers for a project

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_id", nullable = false)
    private ContractorProfile contractor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id")
    private WorkerProfile worker; // nullable if only contractor-level

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id")
    private Skills skill;

    private LocalDate startDate;
    private LocalDate endDate;
    private Integer dailyWage;
    private Integer totalDaysWorked;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status; // Scheduled / Ongoing / Completed / Cancelled

}
