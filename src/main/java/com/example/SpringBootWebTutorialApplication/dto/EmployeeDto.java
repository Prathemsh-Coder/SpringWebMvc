package com.example.SpringBootWebTutorialApplication.dto;

import java.time.LocalDate;

public class EmployeeDto
{
    private Long id;
    private String name;
    private String email;
    private int age;
    private LocalDate dateOfJoining;
    private Boolean  isActive;


    public EmployeeDto()
    {

    }


    public EmployeeDto(Long id, String name, int age, String email, LocalDate dateOfJoining, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.dateOfJoining = dateOfJoining;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
