package com.mahotsav.cricket.service;

import com.mahotsav.cricket.model.PromotionResult;
import com.mahotsav.cricket.repository.PromotionResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionResultService {

    @Autowired
    private PromotionResultRepository promotionResultRepository;

    public List<PromotionResult> getAllResults() {
        return promotionResultRepository.findAll();
    }

    public Optional<PromotionResult> getResultById(Long id) {
        return promotionResultRepository.findById(id);
    }

    public PromotionResult saveResult(PromotionResult result) {
        return promotionResultRepository.save(result);
    }

    public void deleteResult(Long id) {
        promotionResultRepository.deleteById(id);
    }
}
