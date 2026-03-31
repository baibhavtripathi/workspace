package com.cortexflow.caseapp.repo;

import com.cortexflow.caseapp.model.CaseRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CaseRecordRepository extends JpaRepository<CaseRecord, UUID> {
}
