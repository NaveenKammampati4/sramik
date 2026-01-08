package com.middleware.shramik.entity.worker;

import com.middleware.shramik.entity.*;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "worker_profiles")
@Data
public class WorkerProfile extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",unique = true)
    private User user;

    private Integer experienceYears;
    private Double dailyWageAmount;

    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus=AvailabilityStatus.AVAILABLE;

    @Enumerated(EnumType.STRING)
    private DurationType preferredWorkType; // ONE_DAY, WEEK, MONTH
    private Double ratingAvg;
    private Integer totalReviews;

    @ManyToMany
    @JoinTable(
            name = "worker_skills",
            joinColumns = @JoinColumn(name = "worker_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skills> skills=new HashSet<>();

}
