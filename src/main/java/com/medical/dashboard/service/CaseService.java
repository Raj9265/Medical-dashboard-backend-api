package com.medical.dashboard.service;

import com.medical.dashboard.dto.AiTriageResponse;
import com.medical.dashboard.dto.CaseResponse;
import com.medical.dashboard.entity.AiTriage;
import com.medical.dashboard.entity.Case;
import com.medical.dashboard.repository.AiTriageRepository;
import com.medical.dashboard.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CaseService {
    
    @Autowired
    private CaseRepository caseRepository;
    
    @Autowired
    private AiTriageRepository aiTriageRepository;
    
    public List<CaseResponse> getAllCases() {
        List<Case> cases = caseRepository.findAll();
        System.out.println("DEBUG: Loaded " + cases.size() + " cases from DB");
        cases.forEach(c -> System.out.println("Case: " + c.getId() + " - " + c.getTitle()));
        return cases.stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    
    public List<CaseResponse> getCasesByStatus(String status) {
        List<Case> cases = caseRepository.findByStatus(status);
        return cases.stream().map(this::convertToResponse).collect(Collectors.toList());
    }
    
    public Optional<CaseResponse> getCaseById(Long id) {
        Optional<Case> caseOptional = Optional.ofNullable(caseRepository.findByIdWithTriages(id));
        return caseOptional.map(this::convertToResponse);
    }
    
    public long getPendingCasesCount() {
        return caseRepository.countByStatus("In Review"); // Only count pending cases
    }

    public long getTotalCasesCount() {
        return caseRepository.count();
    }
    
    public CaseResponse saveCase(Case caseEntity) {
        Case savedCase = caseRepository.save(caseEntity);
        return convertToResponse(savedCase);
    }
    
    public void deleteCase(Long id) {
        caseRepository.deleteById(id);
    }
    
    private CaseResponse convertToResponse(Case caseEntity) {
        CaseResponse response = new CaseResponse();
        response.setId(caseEntity.getId());
        response.setTitle(caseEntity.getTitle());
        response.setAdded(caseEntity.getAdded());
        response.setPrimaryConcern(caseEntity.getPrimaryConcern());
        response.setClinicalHistory(caseEntity.getClinicalHistory());
        response.setPresentingSymptoms(caseEntity.getPresentingSymptoms());
        response.setPerformanceStatus(caseEntity.getPerformanceStatus());
        response.setLabResults(caseEntity.getLabResults());
        response.setImageType(caseEntity.getImageType());
        response.setImageDate(caseEntity.getImageDate());
        response.setAiSummary(caseEntity.getAiSummary());
        response.setOriginalReferralReport(caseEntity.getOriginalReferralReport());
        response.setViewImageType(caseEntity.getViewImageType());
        response.setDateReceived(caseEntity.getDateReceived());
        response.setStatus(caseEntity.getStatus());
        response.setImageReports(caseEntity.getImageReports());
        
        if (caseEntity.getAiTriages() != null) {
            List<AiTriageResponse> triageResponses = caseEntity.getAiTriages().stream()
                    .map(this::convertTriageToResponse)
                    .collect(Collectors.toList());
            response.setAiTriages(triageResponses);
        }
        
        return response;
    }
    
    private AiTriageResponse convertTriageToResponse(AiTriage aiTriage) {
        AiTriageResponse response = new AiTriageResponse();
        response.setId(aiTriage.getId());
        response.setCaseId(aiTriage.getCaseId());
        response.setTriageFindings(aiTriage.getTriageFindings());
        response.setStage(aiTriage.getStage());
        response.setT(aiTriage.getT());
        response.setN(aiTriage.getN());
        response.setM(aiTriage.getM());
        response.setCarePathway(aiTriage.getCarePathway());
        response.setAiReasoning(aiTriage.getAiReasoning());
        response.setOriginalReferralReport(aiTriage.getOriginalReferralReport());
        return response;
    }
}