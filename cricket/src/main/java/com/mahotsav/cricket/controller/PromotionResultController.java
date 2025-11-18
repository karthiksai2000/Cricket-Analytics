package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.model.PromotionResult;
import com.mahotsav.cricket.service.PromotionResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/results")
public class PromotionResultController {

    @Autowired
    private PromotionResultService promotionResultService;

    @GetMapping
    public List<PromotionResult> getAllResults() {
        return promotionResultService.getAllResults();
    }

    @GetMapping("/{id}")
    public PromotionResult getResult(@PathVariable Long id) {
        return promotionResultService.getResultById(id).orElse(null);
    }

    @PostMapping
    public PromotionResult addResult(@RequestBody PromotionResult result) {
        return promotionResultService.saveResult(result);
    }

    @PutMapping("/{id}")
    public PromotionResult updateResult(@PathVariable Long id, @RequestBody PromotionResult updatedResult) {
        updatedResult.setId(id);
        return promotionResultService.saveResult(updatedResult);
    }

    @DeleteMapping("/{id}")
    public void deleteResult(@PathVariable Long id) {
        promotionResultService.deleteResult(id);
    }
}
