package com.cortexflow.workflow.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "service", "workflow-service",
                "status", "UP",
                "timestamp", OffsetDateTime.now().toString()
        );
    }

    @GetMapping("/demo-task")
    public Map<String, Object> demoTask() {
        return Map.of(
                "taskId", "TASK-001",
                "name", "Manual Review",
                "assignee", "ops-user",
                "status", "OPEN"
        );
    }
}
