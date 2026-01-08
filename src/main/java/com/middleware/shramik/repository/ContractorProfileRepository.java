package com.middleware.shramik.repository;

import com.middleware.shramik.entity.ContractorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractorProfileRepository extends JpaRepository<ContractorProfile, Long> {
}
