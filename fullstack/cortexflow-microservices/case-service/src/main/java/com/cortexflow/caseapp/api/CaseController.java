package com.cortexflow.caseapp.api;

import com.cortexflow.caseapp.model.CaseRecord;
import com.cortexflow.caseapp.repo.CaseRecordRepository;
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
    public List<CaseRecord> list() {
        return repository.findAll();
    }

    @PostMapping
    public CaseRecord create(@RequestBody CreateCaseRequest req) {
        CaseRecord record = new CaseRecord();
        record.setTitle(req.title());
        record.setCustomerId(req.customerId());
        if (req.priority() != null && !req.priority().isBlank()) {
            record.setPriority(req.priority());
        }
        if (req.status() != null && !req.status().isBlank()) {
            record.setStatus(req.status());
        }
        return repository.save(record);
    }

    @PatchMapping("/{id}/status")
    public CaseRecord updateStatus(@PathVariable UUID id, @RequestBody Map<String, String> body) {
        CaseRecord record = repository.findById(id).orElseThrow();
        String status = body.getOrDefault("status", "IN_REVIEW");
        record.setStatus(status);
        return repository.save(record);
    }

    public record CreateCaseRequest(
            @NotBlank String title,
            @NotBlank String customerId,
            String priority,
            String status
    ) {}
}
