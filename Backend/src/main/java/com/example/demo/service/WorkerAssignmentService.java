package com.example.demo.service;

import com.example.demo.exception.BusinessException;
import com.example.demo.model.CaseStatus;
import com.example.demo.model.ServiceCase;
import com.example.demo.repository.ServiceCaseRepository;
import org.springframework.stereotype.Service;

@Service
public class WorkerAssignmentService {

    private final ServiceCaseRepository repository;

    public WorkerAssignmentService(ServiceCaseRepository repository) {
        this.repository = repository;
    }

    /* =========================
       ASSIGN WORKER
       ========================= */
    public ServiceCase assignWorker(Long caseId, Long workerId) {

        ServiceCase serviceCase = repository.findById(caseId)
                .orElseThrow(() ->
                        new BusinessException(
                                "CASE_NOT_FOUND",
                                "Case not found"
                        )
                );

        // 🔒 Lifecycle enforcement
        if (serviceCase.getStatus() != CaseStatus.CREATED) {
            throw new BusinessException(
                    "INVALID_CASE_STATE",
                    "Worker can be assigned only to CREATED cases"
            );
        }

        serviceCase.setWorkerId(workerId);
        serviceCase.setStatus(CaseStatus.ASSIGNED); // ✅ CRITICAL FIX

        return repository.save(serviceCase);
    }
}
