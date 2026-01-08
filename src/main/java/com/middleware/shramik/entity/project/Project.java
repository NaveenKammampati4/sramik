package com.middleware.shramik.entity.project;

import com.middleware.shramik.entity.*;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
@Data
public class Project extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User businessOwner; // BUSINESS

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_contractor_id")
    private ContractorProfile assignedContractor;

    private String projectTitle;

    @Column(length = 2000)
    private String projectDescription;

    private String projectType; // // Electrical, Plumbing, etc.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;

    private Integer budgetTotal;

    private String budgetType; // Fixed / Negotiable

    private LocalDate startDatePreferred;
    private LocalDate endDateExpected;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status;

    @OneToMany(mappedBy = "project",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectSkillRequirement> skillRequirements=new ArrayList<>();


}
