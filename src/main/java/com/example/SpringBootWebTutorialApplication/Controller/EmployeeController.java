package com.example.SpringBootWebTutorialApplication.Controller;

import com.example.SpringBootWebTutorialApplication.dto.EmployeeDto;
import com.example.SpringBootWebTutorialApplication.exceptions.ResourceNotFoundException;
import com.example.SpringBootWebTutorialApplication.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;


@RestController
@RequestMapping("/employees")
public class EmployeeController
{

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService)
    {
        this.employeeService = employeeService;
    }




   @GetMapping(path="{employeeID}")
    public ResponseEntity<EmployeeDto> getEmployeeId(@PathVariable  Long employeeID) throws ResourceNotFoundException {
     EmployeeDto outputEmployeeDto = employeeService.getEmployeeById(employeeID);

     if(outputEmployeeDto==null)
     {
         throw new ResourceNotFoundException("Employee not found with id:"+employeeID);
     }
     return ResponseEntity.ok(outputEmployeeDto);
   }




   @PostMapping()
    public EmployeeDto createEmployee(@RequestBody @Valid    EmployeeDto inputEmployee)
   {
      return employeeService.createEmployee(inputEmployee);
   }



    @GetMapping()
    public ResponseEntity<List<EmployeeDto>> getAllEmployees()
    {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PutMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@RequestBody EmployeeDto employeeDto, @PathVariable Long employeeId) throws ResourceNotFoundException
    {
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId,employeeDto));
    }

    @DeleteMapping(path = "{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById( @PathVariable Long employeeId) throws ResourceNotFoundException {
         boolean done=  employeeService.deleteEmployeeById(employeeId);
         if(done)
             return ResponseEntity.ok(true);
         return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> updatePartialEmployeeById(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId)
    {
        EmployeeDto employeeDto= employeeService.updatePartialEmployeeById(employeeId,updates);
        if(employeeDto==null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(employeeDto);
    }


    //    @GetMapping(path = "getSecretMessage")
//    public String getMySecretMessage()
//   {
//     return "Hello User";
//   }


    //   @PutMapping()
//    public String putEmployee()
//    {
//        return "Hello from PUT";
//    }

    /*@GetMapping
    public String getEmployeeByAge(@RequestParam(required = false)Integer age)
   {
       return "Hi Age is"+age;
   }*/



}
