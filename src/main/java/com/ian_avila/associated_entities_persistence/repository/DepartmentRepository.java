package com.ian_avila.associated_entities_persistence.repository;

import com.ian_avila.associated_entities_persistence.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
