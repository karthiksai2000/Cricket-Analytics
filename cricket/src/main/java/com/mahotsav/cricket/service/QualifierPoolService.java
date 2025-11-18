package com.mahotsav.cricket.service;

import com.mahotsav.cricket.model.QualifierPool;
import com.mahotsav.cricket.repository.QualifierPoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class QualifierPoolService {

    @Autowired
    private QualifierPoolRepository qualifierPoolRepository;

    public List<QualifierPool> getAllQualifierPools() {
        return qualifierPoolRepository.findAll();
    }

    public Optional<QualifierPool> getQualifierPoolById(Long id) {
        return qualifierPoolRepository.findById(id);
    }

    public QualifierPool saveQualifierPool(QualifierPool pool) {
        return qualifierPoolRepository.save(pool);
    }

    public void deleteQualifierPool(Long id) {
        qualifierPoolRepository.deleteById(id);
    }
}
