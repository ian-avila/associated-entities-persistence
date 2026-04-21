package com.ian_avila.associated_entities_persistence.service;

import com.ian_avila.associated_entities_persistence.dto.DepartmentDTO;
import com.ian_avila.associated_entities_persistence.dto.PersonDTO;
import com.ian_avila.associated_entities_persistence.entities.Department;
import com.ian_avila.associated_entities_persistence.entities.Person;
import com.ian_avila.associated_entities_persistence.repository.DepartmentRepository;
import com.ian_avila.associated_entities_persistence.repository.PersonRepository;
import com.ian_avila.associated_entities_persistence.service.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    private final PersonRepository rep;
    private final DepartmentRepository departmentRepository;

    public PersonService(PersonRepository rep, DepartmentRepository departmentRepository) {
        this.rep = rep;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public PersonDTO insert(PersonDTO request) {
        Person person = new Person();

        person.setName(request.getName());
        person.setSalary(request.getSalary());

        if(!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("ID does not exist");
        }
        Department department = departmentRepository.getReferenceById(request.getDepartmentId());

        person.setDepartment(department);
        person = rep.save(person);

        return new PersonDTO(person.getId(), person.getName(), person.getSalary(), person.getDepartment().getId());
    }
}
