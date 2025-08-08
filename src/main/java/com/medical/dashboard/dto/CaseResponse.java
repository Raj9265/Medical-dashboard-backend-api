package com.medical.dashboard.dto;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.LocalDate;
import java.util.List;

public class CaseResponse {
    private Long id;
    private String title;
    private LocalDate added;
    private String primaryConcern;
    private String clinicalHistory;
    private String presentingSymptoms;
    private String performanceStatus;
    private JsonNode labResults;
    private JsonNode imageType;
    private JsonNode imageDate;
    private JsonNode aiSummary;
    private String originalReferralReport;
    private String viewImageType;
    private LocalDate dateReceived;
    private String status;
    private JsonNode imageReports;
    private List<AiTriageResponse> aiTriages;
    
    // Constructors, getters and setters
    public CaseResponse() {}
    
    // Full getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public LocalDate getAdded() { return added; }
    public void setAdded(LocalDate added) { this.added = added; }
    
    public String getPrimaryConcern() { return primaryConcern; }
    public void setPrimaryConcern(String primaryConcern) { this.primaryConcern = primaryConcern; }
    
    public String getClinicalHistory() { return clinicalHistory; }
    public void setClinicalHistory(String clinicalHistory) { this.clinicalHistory = clinicalHistory; }
    
    public String getPresentingSymptoms() { return presentingSymptoms; }
    public void setPresentingSymptoms(String presentingSymptoms) { this.presentingSymptoms = presentingSymptoms; }
    
    public String getPerformanceStatus() { return performanceStatus; }
    public void setPerformanceStatus(String performanceStatus) { this.performanceStatus = performanceStatus; }
    
    public JsonNode getLabResults() { return labResults; }
    public void setLabResults(JsonNode labResults) { this.labResults = labResults; }
    
    public JsonNode getImageType() { return imageType; }
    public void setImageType(JsonNode imageType) { this.imageType = imageType; }
    
    public JsonNode getImageDate() { return imageDate; }
    public void setImageDate(JsonNode imageDate) { this.imageDate = imageDate; }
    
    public JsonNode getAiSummary() { return aiSummary; }
    public void setAiSummary(JsonNode aiSummary) { this.aiSummary = aiSummary; }
    
    public String getOriginalReferralReport() { return originalReferralReport; }
    public void setOriginalReferralReport(String originalReferralReport) { this.originalReferralReport = originalReferralReport; }
    
    public String getViewImageType() { return viewImageType; }
    public void setViewImageType(String viewImageType) { this.viewImageType = viewImageType; }
    
    public LocalDate getDateReceived() { return dateReceived; }
    public void setDateReceived(LocalDate dateReceived) { this.dateReceived = dateReceived; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public JsonNode getImageReports() { return imageReports; }
    public void setImageReports(JsonNode imageReports) { this.imageReports = imageReports; }
    
    public List<AiTriageResponse> getAiTriages() { return aiTriages; }
    public void setAiTriages(List<AiTriageResponse> aiTriages) { this.aiTriages = aiTriages; }
}