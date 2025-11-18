package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.model.QualifierPool;
import com.mahotsav.cricket.service.QualifierPoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/qualifiers")
public class QualifierPoolController {

    @Autowired
    private QualifierPoolService qualifierPoolService;

    @GetMapping
    public List<QualifierPool> getAllQualifierPools() {
        return qualifierPoolService.getAllQualifierPools();
    }

    @GetMapping("/{id}")
    public QualifierPool getQualifierPool(@PathVariable Long id) {
        return qualifierPoolService.getQualifierPoolById(id).orElse(null);
    }

    @PostMapping
    public QualifierPool addQualifierPool(@RequestBody QualifierPool pool) {
        return qualifierPoolService.saveQualifierPool(pool);
    }

    @PutMapping("/{id}")
    public QualifierPool updateQualifierPool(@PathVariable Long id, @RequestBody QualifierPool updatedPool) {
        updatedPool.setId(id);
        return qualifierPoolService.saveQualifierPool(updatedPool);
    }

    @DeleteMapping("/{id}")
    public void deleteQualifierPool(@PathVariable Long id) {
        qualifierPoolService.deleteQualifierPool(id);
    }
}
