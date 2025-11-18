package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.model.PromotionResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromotionResultRepository extends JpaRepository<PromotionResult, Long> {
}
