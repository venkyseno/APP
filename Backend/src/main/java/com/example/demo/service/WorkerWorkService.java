package com.example.demo.service;

import com.example.demo.exception.BusinessException;
import com.example.demo.model.CaseStatus;
import com.example.demo.model.ServiceCase;
import com.example.demo.repository.ServiceCaseRepository;
import org.springframework.stereotype.Service;

@Service
public class WorkerWorkService {

    private final ServiceCaseRepository repository;

    public WorkerWorkService(ServiceCaseRepository repository) {
        this.repository = repository;
    }

    /* =========================
       START WORK
       ========================= */
    public ServiceCase startWork(Long caseId, Long workerId) {

        ServiceCase serviceCase = repository.findById(caseId)
                .orElseThrow(() ->
                        new BusinessException(
                                "CASE_NOT_FOUND",
                                "Case not found"
                        )
                );

        if (serviceCase.getStatus() != CaseStatus.ASSIGNED) {
            throw new BusinessException(
                    "INVALID_CASE_STATE",
                    "Work can start only on ASSIGNED cases"
            );
        }

        if (!workerId.equals(serviceCase.getWorkerId())) {
            throw new BusinessException(
                    "UNAUTHORIZED_WORKER",
                    "This worker is not assigned to the case"
            );
        }

        serviceCase.setStatus(CaseStatus.IN_PROGRESS);

        return repository.save(serviceCase);
    }
}
