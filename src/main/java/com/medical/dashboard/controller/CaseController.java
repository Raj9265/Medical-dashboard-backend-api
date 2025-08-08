package com.medical.dashboard.controller;

import com.medical.dashboard.dto.CaseResponse;
import com.medical.dashboard.dto.MessageResponse;
import com.medical.dashboard.repository.CaseRepository;
import com.medical.dashboard.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/cases")
public class CaseController {
    
    @Autowired
    private CaseService caseService;
    
    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<CaseResponse>> getAllCases() {
        List<CaseResponse> cases = caseService.getAllCases();
        return ResponseEntity.ok(cases);
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<CaseResponse>> getCasesByStatus(@PathVariable String status) {
        List<CaseResponse> cases = caseService.getCasesByStatus(status);
        return ResponseEntity.ok(cases);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<?> getCaseById(@PathVariable Long id) {
        Optional<CaseResponse> caseResponse = caseService.getCaseById(id);
        if (caseResponse.isPresent()) {
            return ResponseEntity.ok(caseResponse.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/dashboard/stats")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Use the count methods instead of fetching all cases
        long totalCases = caseService.getTotalCasesCount();
        long pendingCases = caseService.getTotalCasesCount();
        
        stats.put("pendingCases", pendingCases);
        stats.put("totalCases", totalCases);
        
        // Add some debug logging
        System.out.println("DEBUG - Dashboard Stats:");
        System.out.println("Total cases: " + totalCases);
        System.out.println("Pending cases: " + pendingCases);
        
        return ResponseEntity.ok(stats);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCase(@PathVariable Long id) {
        try {
            caseService.deleteCase(id);
            return ResponseEntity.ok(new MessageResponse("Case deleted successfully!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Could not delete case!"));
        }
    }
}