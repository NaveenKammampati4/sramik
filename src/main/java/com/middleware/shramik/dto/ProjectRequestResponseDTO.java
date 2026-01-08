package com.middleware.shramik.dto;

import com.middleware.shramik.entity.RequestDirection;
import com.middleware.shramik.entity.RequestStatus;
import lombok.Data;

@Data
public class ProjectRequestResponseDTO {

    private Long id;
    private Long projectId;
    private Long ownerId;
    private Long contractorId;
    private RequestDirection direction;
    private RequestStatus status;
    private Integer proposedBudget;
    private String message;
}
