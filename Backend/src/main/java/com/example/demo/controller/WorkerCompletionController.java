package com.example.demo.controller;

import com.example.demo.api.SuccessResponse;
import com.example.demo.model.ServiceCase;
import com.example.demo.service.WorkerCompletionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin
public class WorkerCompletionController {

    private final WorkerCompletionService completionService;

    public WorkerCompletionController(WorkerCompletionService completionService) {
        this.completionService = completionService;
    }

    @PostMapping("/{id}/complete-work")
    public SuccessResponse<ServiceCase> completeWork(
            @PathVariable Long id,
            @RequestParam Long workerId
    ) {
        return SuccessResponse.ok(
                completionService.markWorkCompleted(id, workerId)
        );
    }
}
