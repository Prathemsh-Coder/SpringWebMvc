package com.example.SpringBootWebTutorialApplication.repositories;

import com.example.SpringBootWebTutorialApplication.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EmployeeRepository implements JpaRepository<EmployeeEntity,Long>
{

}
