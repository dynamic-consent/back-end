package com.example.dynamicconsent.domain.repository;

import com.example.dynamicconsent.domain.model.ConsentPurpose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsentPurposeRepository extends JpaRepository<ConsentPurpose, Long> {

    @Query("SELECT cp FROM ConsentPurpose cp WHERE cp.organization.orgId = :orgId AND cp.isActive = true ORDER BY cp.isMandatory DESC, cp.purpose ASC")
    List<ConsentPurpose> findByOrganizationOrgId(@Param("orgId") String orgId);

    @Query("SELECT cp FROM ConsentPurpose cp WHERE cp.organization.orgId = :orgId AND cp.purpose = :purpose AND cp.isActive = true")
    Optional<ConsentPurpose> findByOrganizationOrgIdAndPurpose(@Param("orgId") String orgId, @Param("purpose") String purpose);
}

