package com.example.SpringBootWebTutorialApplication.Controller;

import com.example.SpringBootWebTutorialApplication.dto.EmployeeDto;
import com.example.SpringBootWebTutorialApplication.entities.EmployeeEntity;
import com.example.SpringBootWebTutorialApplication.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController
{
    @Autowired
    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository)
    {
        this.employeeRepository=employeeRepository;
    }

    @GetMapping(path = "getSecretMessage")
    public String getMySecretMessage()
   {
     return "Hello User";
   }


   @GetMapping(path="{employeeID}")
    public Optional<EmployeeEntity> getEmployeeId(@PathVariable  Long employeeID)
   {
     return employeeRepository.findById(employeeID);
   }

   /*@GetMapping
    public String getEmployeeByAge(@RequestParam(required = false)Integer age)
   {
       return "Hi Age is"+age;
   }*/

   @PostMapping()
    public EmployeeEntity createEmployee(@RequestBody EmployeeEntity inputEmployee)
   {
      return employeeRepository.save(inputEmployee);
   }

   @PutMapping()
    public String putEmployee()
    {
        return "Hello from PUT";
    }

    @GetMapping()
    public List<EmployeeEntity> getAllEmployees()
    {
        return employeeRepository.findAll();
    }

}
