package com.middleware.shramik.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "contractor_profiles")
@Data
public class ContractorProfile extends BaseEntity{

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",unique = true)
    private User user;

    private String businessName;
    private String businessType;
    private Integer yearsOfExperience;
    private Double ratingAvg;
    private Integer totalReviews;

    @ManyToMany
    @JoinTable(
            name = "contractor_skills",
            joinColumns = @JoinColumn(name = "contractor_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skills> skills=new HashSet<>();

}
