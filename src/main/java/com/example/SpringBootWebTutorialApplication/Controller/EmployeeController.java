package com.example.SpringBootWebTutorialApplication.Controller;

import com.example.SpringBootWebTutorialApplication.dto.EmployeeDto;
import com.example.SpringBootWebTutorialApplication.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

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
    public EmployeeDto getEmployeeId(@PathVariable  Long employeeID)
   {
     return new EmployeeDto(employeeID,"Pat",35,"pat@gmail.com", LocalDate.of(1980,7,19),true);
   }

   @GetMapping
    public String getEmployeeByAge(@RequestParam(required = false)Integer age)
   {
       return "Hi Age is"+age;
   }

   @PostMapping()
    public EmployeeDto createEmployee(@RequestBody EmployeeDto inputEmployee)
   {
      inputEmployee.setId(100L);
      return inputEmployee;
   }

   @PutMapping()
    public String putEmployee()
    {
        return "Hello from PUT";
    }
}
