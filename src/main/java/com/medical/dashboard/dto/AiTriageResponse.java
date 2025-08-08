package com.medical.dashboard.dto;

public class AiTriageResponse {
    private Long id;
    private Long caseId;
    private String triageFindings;
    private String stage;
    private String t;
    private String n;
    private String m;
    private String carePathway;
    private String aiReasoning;
    private String originalReferralReport;
    
    // Constructors, getters and setters
    public AiTriageResponse() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getCaseId() { return caseId; }
    public void setCaseId(Long caseId) { this.caseId = caseId; }
    
    public String getTriageFindings() { return triageFindings; }
    public void setTriageFindings(String triageFindings) { this.triageFindings = triageFindings; }
    
    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }
    
    public String getT() { return t; }
    public void setT(String t) { this.t = t; }
    
    public String getN() { return n; }
    public void setN(String n) { this.n = n; }
    
    public String getM() { return m; }
    public void setM(String m) { this.m = m; }
    
    public String getCarePathway() { return carePathway; }
    public void setCarePathway(String carePathway) { this.carePathway = carePathway; }
    
    public String getAiReasoning() { return aiReasoning; }
    public void setAiReasoning(String aiReasoning) { this.aiReasoning = aiReasoning; }
    
    public String getOriginalReferralReport() { return originalReferralReport; }
    public void setOriginalReferralReport(String originalReferralReport) { this.originalReferralReport = originalReferralReport; }
}