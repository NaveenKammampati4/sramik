package com.middleware.shramik.entity.worker;

import com.middleware.shramik.entity.BaseEntity;
import com.middleware.shramik.entity.ContractorProfile;
import com.middleware.shramik.entity.RequestStatus;
import com.middleware.shramik.entity.Skills;
import com.middleware.shramik.entity.project.Project;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bulk_worker_requests")
@Data
public class BulkWorkerRequest extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_id", nullable = false)
    private ContractorProfile contractor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skills skill;

    private Integer requiredCount;

    private Integer dailyWageOffered;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.PENDING;

    @OneToMany(mappedBy = "bulkRequest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BulkWorkerRequestResponse> responses = new ArrayList<>();

}
