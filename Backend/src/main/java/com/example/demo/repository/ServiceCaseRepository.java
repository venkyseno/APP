package com.example.demo.repository;

import com.example.demo.model.ServiceCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceCaseRepository
        extends JpaRepository<ServiceCase, Long> {
}
