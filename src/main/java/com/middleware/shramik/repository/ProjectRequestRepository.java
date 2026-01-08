package com.middleware.shramik.repository;

import com.middleware.shramik.entity.RequestStatus;
import com.middleware.shramik.entity.project.ProjectRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRequestRepository extends JpaRepository<ProjectRequest, Long> {

    List<ProjectRequest> findByProjectId(Long projectId);

    List<ProjectRequest> findByContractorIdAndStatus(Long contractorId, RequestStatus status);
}
