package com.ian_avila.associated_entities_persistence.repository;

import com.ian_avila.associated_entities_persistence.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
