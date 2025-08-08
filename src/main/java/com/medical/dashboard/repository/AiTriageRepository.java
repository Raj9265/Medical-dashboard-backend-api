package com.medical.dashboard.repository;

import com.medical.dashboard.entity.AiTriage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AiTriageRepository extends JpaRepository<AiTriage, Long> {
    
    List<AiTriage> findByCaseId(Long caseId);
    
    Optional<AiTriage> findFirstByCaseIdOrderByIdDesc(Long caseId);
}
