package com.middleware.shramik.service;

import com.middleware.shramik.repository.ContractorProfileRepository;
import com.middleware.shramik.repository.LocationRepository;
import com.middleware.shramik.repository.ProjectRepository;
import com.middleware.shramik.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ContractorProfileRepository contractorProfileRepository;
    private final LocationRepository locationRepository;

    public ProjectService(ProjectRepository projectRepository, UserRepository userRepository, ContractorProfileRepository contractorProfileRepository, LocationRepository locationRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.contractorProfileRepository = contractorProfileRepository;
        this.locationRepository = locationRepository;
    }


}
