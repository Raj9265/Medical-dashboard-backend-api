package com.medical.dashboard.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "ai_triage")
public class AiTriage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_table_id")
    private Long caseId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "case_table_id", insertable = false, updatable = false)
    @JsonBackReference
    private Case caseEntity;

    @Column(name = "triage_findings", columnDefinition = "TEXT")
    private String triageFindings;

    @Column(name = "stage", length = 10)
    private String stage;

    @Column(name = "t", length = 10)
    private String t;

    @Column(name = "n", length = 10)
    private String n;

    @Column(name = "m", length = 10)
    private String m;

    @Column(name = "care_pathway", columnDefinition = "TEXT")
    private String carePathway;

    @Column(name = "ai_reasoning", columnDefinition = "TEXT")
    private String aiReasoning;

    @Column(name = "original_referral_report", columnDefinition = "TEXT")
    private String originalReferralReport;

    // Constructors
    public AiTriage() {}

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCaseId() {
        return caseId;
    }

    public void setCaseId(Long caseId) {
        this.caseId = caseId;
    }

    public Case getCaseEntity() {
        return caseEntity;
    }

    public void setCaseEntity(Case caseEntity) {
        this.caseEntity = caseEntity;
    }

    public String getTriageFindings() {
        return triageFindings;
    }

    public void setTriageFindings(String triageFindings) {
        this.triageFindings = triageFindings;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public String getT() {
        return t;
    }

    public void setT(String t) {
        this.t = t;
    }

    public String getN() {
        return n;
    }

    public void setN(String n) {
        this.n = n;
    }

    public String getM() {
        return m;
    }

    public void setM(String m) {
        this.m = m;
    }

    public String getCarePathway() {
        return carePathway;
    }

    public void setCarePathway(String carePathway) {
        this.carePathway = carePathway;
    }

    public String getAiReasoning() {
        return aiReasoning;
    }

    public void setAiReasoning(String aiReasoning) {
        this.aiReasoning = aiReasoning;
    }

    public String getOriginalReferralReport() {
        return originalReferralReport;
    }

    public void setOriginalReferralReport(String originalReferralReport) {
        this.originalReferralReport = originalReferralReport;
    }
}