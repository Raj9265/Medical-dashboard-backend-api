package com.medical.dashboard.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "case_table")
public class Case {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "title")
    private String title;
    
    @Column(name = "added")
    private LocalDate added;
    
    @Column(name = "primary_concern", columnDefinition = "TEXT")
    private String primaryConcern;
    
    @Column(name = "clinical_history", columnDefinition = "TEXT")
    private String clinicalHistory;
    
    @Column(name = "presenting_symptoms", columnDefinition = "TEXT")
    private String presentingSymptoms;
    
    @Column(name = "performance_status")
    private String performanceStatus;
    
    @Column(name = "lab_results", columnDefinition = "JSON")
    @Convert(converter = JsonNodeConverter.class)
    private JsonNode labResults;
    
    @Column(name = "image_type", columnDefinition = "JSON")
    @Convert(converter = JsonNodeConverter.class)
    private JsonNode imageType;
    
    @Column(name = "image_date", columnDefinition = "JSON")
    @Convert(converter = JsonNodeConverter.class)
    private JsonNode imageDate;
    
    @Column(name = "ai_summary", columnDefinition = "JSON")
    @Convert(converter = JsonNodeConverter.class)
    private JsonNode aiSummary;
    
    @Column(name = "original_referral_report", columnDefinition = "TEXT")
    private String originalReferralReport;
    
    @Column(name = "view_image_type")
    private String viewImageType;
    
    @Column(name = "date_received")
    private LocalDate dateReceived;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "image_reports", columnDefinition = "JSON")
    @Convert(converter = JsonNodeConverter.class)
    private JsonNode imageReports;
    
    @OneToMany(mappedBy = "caseEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<AiTriage> aiTriages;
    
    // Constructors
    public Case() {}
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public LocalDate getAdded() {
        return added;
    }
    
    public void setAdded(LocalDate added) {
        this.added = added;
    }
    
    public String getPrimaryConcern() {
        return primaryConcern;
    }
    
    public void setPrimaryConcern(String primaryConcern) {
        this.primaryConcern = primaryConcern;
    }
    
    public String getClinicalHistory() {
        return clinicalHistory;
    }
    
    public void setClinicalHistory(String clinicalHistory) {
        this.clinicalHistory = clinicalHistory;
    }
    
    public String getPresentingSymptoms() {
        return presentingSymptoms;
    }
    
    public void setPresentingSymptoms(String presentingSymptoms) {
        this.presentingSymptoms = presentingSymptoms;
    }
    
    public String getPerformanceStatus() {
        return performanceStatus;
    }
    
    public void setPerformanceStatus(String performanceStatus) {
        this.performanceStatus = performanceStatus;
    }
    
    public JsonNode getLabResults() {
        return labResults;
    }
    
    public void setLabResults(JsonNode labResults) {
        this.labResults = labResults;
    }
    
    public JsonNode getImageType() {
        return imageType;
    }
    
    public void setImageType(JsonNode imageType) {
        this.imageType = imageType;
    }
    
    public JsonNode getImageDate() {
        return imageDate;
    }
    
    public void setImageDate(JsonNode imageDate) {
        this.imageDate = imageDate;
    }
    
    public JsonNode getAiSummary() {
        return aiSummary;
    }
    
    public void setAiSummary(JsonNode aiSummary) {
        this.aiSummary = aiSummary;
    }
    
    public String getOriginalReferralReport() {
        return originalReferralReport;
    }
    
    public void setOriginalReferralReport(String originalReferralReport) {
        this.originalReferralReport = originalReferralReport;
    }
    
    public String getViewImageType() {
        return viewImageType;
    }
    
    public void setViewImageType(String viewImageType) {
        this.viewImageType = viewImageType;
    }
    
    public LocalDate getDateReceived() {
        return dateReceived;
    }
    
    public void setDateReceived(LocalDate dateReceived) {
        this.dateReceived = dateReceived;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public JsonNode getImageReports() {
        return imageReports;
    }
    
    public void setImageReports(JsonNode imageReports) {
        this.imageReports = imageReports;
    }
    
    public List<AiTriage> getAiTriages() {
        return aiTriages;
    }
    
    public void setAiTriages(List<AiTriage> aiTriages) {
        this.aiTriages = aiTriages;
    }
}