package com.ian_avila.associated_entities_persistence.service;

import com.ian_avila.associated_entities_persistence.entities.Department;
import com.ian_avila.associated_entities_persistence.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

}
