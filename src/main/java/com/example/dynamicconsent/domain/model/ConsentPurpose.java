package com.example.dynamicconsent.domain.model;

import com.example.dynamicconsent.domain.model.enums.ConsentScope;
import com.example.dynamicconsent.domain.model.enums.DataSensitivity;
import jakarta.persistence.*;
import java.util.Set;

/**
 * Organization별 동의 항목 템플릿
 * 실제 사용자 동의(Consent)는 이 템플릿을 기반으로 생성됨
 */
@Entity
@Table(name = "consent_purposes")
public class ConsentPurpose extends BaseEntity {

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    @Column(nullable = false, length = 500)
    private String purpose; // 동의 항목 이름

    @Column(nullable = false)
    private Boolean isMandatory; // 필수 여부

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DataSensitivity sensitivity;

    @ElementCollection(targetClass = ConsentScope.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "consent_purpose_scopes", joinColumns = @JoinColumn(name = "consent_purpose_id"))
    @Column(name = "scope")
    private Set<ConsentScope> scopes;

    @Column
    private String description; // 동의 항목 설명

    @Column
    private Boolean isActive = true;

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public Boolean getIsMandatory() {
        return isMandatory;
    }

    public void setIsMandatory(Boolean isMandatory) {
        this.isMandatory = isMandatory;
    }

    public DataSensitivity getSensitivity() {
        return sensitivity;
    }

    public void setSensitivity(DataSensitivity sensitivity) {
        this.sensitivity = sensitivity;
    }

    public Set<ConsentScope> getScopes() {
        return scopes;
    }

    public void setScopes(Set<ConsentScope> scopes) {
        this.scopes = scopes;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}

