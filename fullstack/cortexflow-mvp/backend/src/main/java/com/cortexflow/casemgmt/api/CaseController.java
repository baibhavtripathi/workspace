package com.cortexflow.casemgmt.api;

import com.cortexflow.casemgmt.model.CaseRecord;
import com.cortexflow.casemgmt.repo.CaseRecordRepository;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseController {

    private final CaseRecordRepository repository;

    @GetMapping
    public List<CaseRecord> findAll() {
        return repository.findAll();
    }

    @PostMapping
    public CaseRecord create(@RequestBody CreateCaseRequest request) {
        CaseRecord record = CaseRecord.builder()
            .title(request.title())
            .customerId(request.customerId())
            .priority(request.priority())
            .status("NEW")
            .build();
        return repository.save(record);
    }

    @PatchMapping("/{id}/status")
    public CaseRecord updateStatus(@PathVariable UUID id, @RequestBody Map<String, String> body) {
        CaseRecord record = repository.findById(id).orElseThrow();
        record.setStatus(body.getOrDefault("status", record.getStatus()));
        return repository.save(record);
    }

    public record CreateCaseRequest(
        @NotBlank String title,
        @NotBlank String customerId,
        @NotBlank String priority
    ) {}
}
