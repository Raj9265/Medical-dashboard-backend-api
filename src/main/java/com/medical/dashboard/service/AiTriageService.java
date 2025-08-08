package com.medical.dashboard.service;

import com.medical.dashboard.dto.AiTriageResponse;
import com.medical.dashboard.entity.AiTriage;
import com.medical.dashboard.repository.AiTriageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class AiTriageService {
    
    @Autowired
    private AiTriageRepository aiTriageRepository;
    
    public List<AiTriageResponse> getTriagesByCaseId(Long caseId) {
        List<AiTriage> triages = aiTriageRepository.findByCaseId(caseId);
        return triages.stream().map(this::convertToResponse).collect(Collectors.toList());
    }
    
    public Optional<AiTriageResponse> getLatestTriageByCaseId(Long caseId) {
        Optional<AiTriage> triageOptional = aiTriageRepository.findFirstByCaseIdOrderByIdDesc(caseId);
        return triageOptional.map(this::convertToResponse);
    }
    
    public AiTriageResponse saveTriage(AiTriage aiTriage) {
        AiTriage savedTriage = aiTriageRepository.save(aiTriage);
        return convertToResponse(savedTriage);
    }
    
    private AiTriageResponse convertToResponse(AiTriage aiTriage) {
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