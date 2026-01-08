package com.middleware.shramik.entity.project;

import com.middleware.shramik.entity.BaseEntity;
import com.middleware.shramik.entity.Skills;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "project_skill_requirements")
@Data
public class ProjectSkillRequirement extends BaseEntity {

    // Defines how many workers of what skill are needed

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id",nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skills skill;

    private Integer requiredCount; // (e.g., 2 electricians, 3 plumber)
    private Integer minExperienceYears;
    private Integer dailyWageOfferedMin;
    private Integer dailyWageOfferedMax;
    private String notes;
}
