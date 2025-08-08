package com.medical.dashboard.repository;

import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.medical.dashboard.entity.Case;

@Repository
public interface CaseRepository extends JpaRepository<Case, Long> {
    
    List<Case> findByStatus(String status);
    
    @Query("SELECT c FROM Case c LEFT JOIN FETCH c.aiTriages WHERE c.id = :id")
    Case findByIdWithTriages(Long id);
    
     
    @Query("SELECT COUNT(c) FROM Case c WHERE c.status = :status")
    long countByStatus(String status);
    
    // New methods for dashboard stats
    @Query("SELECT c FROM Case c ORDER BY c.added DESC")
    List<Case> findTopNByOrderByAddedDesc(PageRequest pageRequest);
    
    // Helper method to get recent cases with limit
    default List<Case> findTopNByOrderByAddedDesc(int limit) {
        return findTopNByOrderByAddedDesc(PageRequest.of(0, limit));
    }
    
    // Count cases without AI triage (if you want this logic)
    @Query("SELECT COUNT(c) FROM Case c WHERE c.aiTriages IS EMPTY")
    long countCasesWithoutTriage();
}