package com.example.demo.controller;

import com.example.demo.api.SuccessResponse;
import com.example.demo.model.ServiceCase;
import com.example.demo.service.WorkerAssignmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin
public class WorkerAssignmentController {

    private final WorkerAssignmentService assignmentService;

    public WorkerAssignmentController(WorkerAssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping("/{id}/assign-worker")
    public SuccessResponse<ServiceCase> assignWorker(
            @PathVariable Long id,
            @RequestParam Long workerId
    ) {
        return SuccessResponse.ok(
                assignmentService.assignWorker(id, workerId)
        );
    }
}
