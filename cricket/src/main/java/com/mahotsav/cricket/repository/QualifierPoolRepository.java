package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.model.QualifierPool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QualifierPoolRepository extends JpaRepository<QualifierPool, Long> {
}
