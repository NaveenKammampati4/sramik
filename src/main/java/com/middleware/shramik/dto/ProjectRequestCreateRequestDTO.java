package com.middleware.shramik.dto;
import com.middleware.shramik.entity.RequestDirection;
import lombok.Data;

// Request DTO: Owner ↔ Contractor
@Data
public class ProjectRequestCreateRequestDTO {

    private Long projectId;

    private Long ownerId;

    private Long contractorId;

    private RequestDirection direction; // OWNER_TO_CONTRACTOR / CONTRACTOR_TO_OWNER

    private String message;
    private Integer proposedBudget;

}
