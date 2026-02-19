package com.example.demo.controller;

import com.example.demo.api.SuccessResponse;
import com.example.demo.dto.CloseCaseRequest;
import com.example.demo.dto.CreateCaseRequest;
import com.example.demo.model.ServiceCase;
import com.example.demo.service.ServiceCaseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin
public class ServiceCaseController {

    private final ServiceCaseService service;

    public ServiceCaseController(ServiceCaseService service) {
        this.service = service;
    }

    // STEP 1: Create case
    @PostMapping
    public SuccessResponse<ServiceCase> createCase(
            @RequestBody CreateCaseRequest request
    ) {
        return SuccessResponse.ok(service.createCase(request));
    }

    // STEP 2: Get case by ID
    @GetMapping("/{id}")
    public SuccessResponse<ServiceCase> getCase(@PathVariable Long id) {
        return SuccessResponse.ok(service.getCaseById(id));
    }

    // STEP 3: Close case (TEMP userId via header)
    @PostMapping("/{id}/close")
    public SuccessResponse<ServiceCase> closeCase(
            @PathVariable Long id,
            @RequestBody CloseCaseRequest request,
            @RequestHeader(name = "X-USER-ID", required = false) Long userId
    ) {
        return SuccessResponse.ok(
                service.closeCase(id, request, userId)
        );
    }
}
