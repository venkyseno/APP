package com.example.demo.service;

import com.example.demo.dto.CloseCaseRequest;
import com.example.demo.dto.CreateCaseRequest;
import com.example.demo.exception.BusinessException;
import com.example.demo.model.*;
import com.example.demo.repository.ServiceCaseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServiceCaseService {

    private final ServiceCaseRepository repository;
    private final WalletService walletService;
    private final AuditService auditService;

    public ServiceCaseService(
            ServiceCaseRepository repository,
            WalletService walletService,
            AuditService auditService
    ) {
        this.repository = repository;
        this.walletService = walletService;
        this.auditService = auditService;
    }

    /* =========================
       CREATE CASE
       ========================= */
    public ServiceCase createCase(CreateCaseRequest request) {

        ServiceCase serviceCase = ServiceCase.builder()
                .serviceId(request.getServiceId())
                .description(request.getDescription())
                .customerPhone(request.getCustomerPhone())
                .assistedByUserId(request.getAssistedByUserId())
                .status(CaseStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        ServiceCase saved = repository.save(serviceCase);

        auditService.log(
                AuditAction.CASE_CREATED,
                request.getAssistedByUserId(),
                saved.getId()
        );

        return saved;
    }

    /* =========================
       GET CASE
       ========================= */
    public ServiceCase getCaseById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "CASE_NOT_FOUND",
                                "Case not found"
                        )
                );
    }

    /* =========================
       CLOSE CASE (ADMIN)
       ========================= */
    public ServiceCase closeCase(
            Long caseId,
            CloseCaseRequest request,
            Long adminId
    ) {

        ServiceCase serviceCase = getCaseById(caseId);

        if (serviceCase.getStatus() == CaseStatus.CLOSED) {
            return serviceCase;
        }

        if (serviceCase.getStatus() != CaseStatus.IN_PROGRESS) {
            throw new BusinessException(
                    "INVALID_CASE_STATE",
                    "Case must be IN_PROGRESS before closing"
            );
        }

        serviceCase.setServiceAmount(request.getServiceAmount());
        serviceCase.setStatus(CaseStatus.CLOSED);

        ServiceCase saved = repository.save(serviceCase);

        if (saved.getAssistedByUserId() != null) {

            BigDecimal cashback =
                    request.getServiceAmount()
                            .multiply(BigDecimal.valueOf(0.10));

            walletService.creditCashback(
                    saved.getAssistedByUserId(),
                    saved.getId(),
                    cashback
            );
        }

        auditService.log(
                AuditAction.CASE_CLOSED,
                adminId,
                saved.getId()
        );

        return saved;
    }

    /* =========================
       GET CASES BY WORKER
       ========================= */
    public List<ServiceCase> getCasesByWorker(Long workerId) {
        return repository.findByWorkerId(workerId);
    }
}
