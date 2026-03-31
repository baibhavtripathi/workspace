package com.cortexflow.casemgmt.repo;

import com.cortexflow.casemgmt.model.CaseRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CaseRecordRepository extends JpaRepository<CaseRecord, UUID> {
}
