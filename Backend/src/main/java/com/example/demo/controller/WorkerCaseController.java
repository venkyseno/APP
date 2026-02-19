package com.example.demo.controller;

import com.example.demo.api.SuccessResponse;
import com.example.demo.model.ServiceCase;
import com.example.demo.service.ServiceCaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/worker")
@CrossOrigin
public class WorkerCaseController {

    private final ServiceCaseService serviceCaseService;

    public WorkerCaseController(ServiceCaseService serviceCaseService) {
        this.serviceCaseService = serviceCaseService;
    }

    @GetMapping("/cases/{workerId}")
    public SuccessResponse<List<ServiceCase>> getWorkerCases(
            @PathVariable Long workerId
    ) {
        return SuccessResponse.ok(
                serviceCaseService.getCasesByWorker(workerId)
        );
    }
}
