package com.example.demo.config;

import com.example.demo.model.ServiceItem;
import com.example.demo.repository.ServiceItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final ServiceItemRepository repository;

    public DataInitializer(ServiceItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {

            repository.save(ServiceItem.builder()
                    .name("Electrician")
                    .description("Electrical repair and installation")
                    .active(true)
                    .build());

            repository.save(ServiceItem.builder()
                    .name("Plumber")
                    .description("Plumbing repair and installation")
                    .active(true)
                    .build());

            repository.save(ServiceItem.builder()
                    .name("AC Repair")
                    .description("Air conditioner service")
                    .active(true)
                    .build());
        }
    }
}
