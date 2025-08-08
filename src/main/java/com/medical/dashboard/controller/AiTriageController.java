package com.medical.dashboard.controller;

import com.medical.dashboard.dto.AiTriageResponse;
import com.medical.dashboard.dto.JwtResponse;
import com.medical.dashboard.dto.LoginRequest;
import com.medical.dashboard.dto.MessageResponse;
import com.medical.dashboard.entity.User;
import com.medical.dashboard.security.JwtUtils;
import com.medical.dashboard.service.AiTriageService;
import com.medical.dashboard.service.UserDetailsServiceImpl;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/triage")
public class AiTriageController {
    
    @Autowired
    private AiTriageService aiTriageService;
    
    @GetMapping("/case/{caseId}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<AiTriageResponse>> getTriagesByCaseId(@PathVariable Long caseId) {
        List<AiTriageResponse> triages = aiTriageService.getTriagesByCaseId(caseId);
        return ResponseEntity.ok(triages);
    }
    
    @GetMapping("/case/{caseId}/latest")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<?> getLatestTriageByCaseId(@PathVariable Long caseId) {
        Optional<AiTriageResponse> triage = aiTriageService.getLatestTriageByCaseId(caseId);
        if (triage.isPresent()) {
            return ResponseEntity.ok(triage.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}