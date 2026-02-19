package com.example.demo.controller;

import com.example.demo.api.SuccessResponse;
import com.example.demo.model.ServiceCase;
import com.example.demo.service.WorkerWorkService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin
public class WorkerWorkController {

    private final WorkerWorkService workService;

    public WorkerWorkController(WorkerWorkService workService) {
        this.workService = workService;
    }

    @PostMapping("/{id}/start-work")
    public SuccessResponse<ServiceCase> startWork(
            @PathVariable Long id,
            @RequestParam Long workerId
    ) {
        return SuccessResponse.ok(
                workService.startWork(id, workerId)
        );
    }
}
