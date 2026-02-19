package com.example.demo.service;

import com.example.demo.exception.InvalidLifecycleTransitionException;
import com.example.demo.model.CaseStatus;
import com.example.demo.model.ServiceCase;
import com.example.demo.repository.ServiceCaseRepository;
import org.springframework.stereotype.Service;

@Service
public class WorkerCompletionService {

    private final ServiceCaseRepository caseRepository;

    public WorkerCompletionService(ServiceCaseRepository caseRepository) {
        this.caseRepository = caseRepository;
    }

    public ServiceCase markWorkCompleted(Long caseId, Long workerId) {

        ServiceCase serviceCase = caseRepository.findById(caseId)
                .orElseThrow(() -> new InvalidLifecycleTransitionException("Case not found"));

        if (serviceCase.getStatus() != CaseStatus.IN_PROGRESS) {
            throw new InvalidLifecycleTransitionException(
                    "Only IN_PROGRESS cases can be completed"
            );
        }

        if (!workerId.equals(serviceCase.getWorkerId())) {
            throw new InvalidLifecycleTransitionException(
                    "Only assigned worker can complete the work"
            );
        }

        // IMPORTANT:
        // We do NOT close the case here
        // Payment & commission logic stays in closeCase()
        return serviceCase;
    }
}
