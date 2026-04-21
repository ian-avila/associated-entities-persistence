package com.ian_avila.associated_entities_persistence.dto;

public class PersonDTO {

    private Long id;

    private String name;
    private Double salary;

    private Long departmentId;

    public PersonDTO() {
    }

    public PersonDTO(Long id, String name, Double salary, Long departmentId) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    public Long getDepartmentId() {
        return departmentId;
    }
}

