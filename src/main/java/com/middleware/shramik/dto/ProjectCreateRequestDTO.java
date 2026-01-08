package com.middleware.shramik.dto;

import jakarta.persistence.Column;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

// Project creation from Business Owner
@Data
public class ProjectCreateRequestDTO {

    private Long ownerId;
    private String projectTitle;
    private String projectDescription;
    private String projectType;

    private Long locationId;

    private Integer budgetTotal;

    private String budgetType;

    private LocalDate startDatePreferred;
    private LocalDate endDateExpected;
}
