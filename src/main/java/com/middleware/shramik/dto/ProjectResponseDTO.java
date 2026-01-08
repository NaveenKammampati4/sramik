package com.middleware.shramik.dto;

import com.middleware.shramik.entity.project.ProjectStatus;
import jakarta.persistence.Column;
import lombok.Data;


@Data
public class ProjectResponseDTO {

    private Long id;
    private String projectTitle;
    private String projectDescription;
    private String projectType;
    private Integer budgetTotal;
    private String budgetType;
    private ProjectStatus status;
    private Long ownerId;
    private Long assignedContractorId;
}
