package com.example.SpringBootWebTutorialApplication.Controller;

import com.example.SpringBootWebTutorialApplication.dto.EmployeeDto;
import com.example.SpringBootWebTutorialApplication.services.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/employees")
public class EmployeeController
{

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService)
    {
        this.employeeService = employeeService;
    }

//    @GetMapping(path = "getSecretMessage")
//    public String getMySecretMessage()
//   {
//     return "Hello User";
//   }


   @GetMapping(path="{employeeID}")
    public EmployeeDto getEmployeeId(@PathVariable  Long employeeID)
   {
     return employeeService.getEmployeeById(employeeID);
   }

   /*@GetMapping
    public String getEmployeeByAge(@RequestParam(required = false)Integer age)
   {
       return "Hi Age is"+age;
   }*/

   @PostMapping()
    public EmployeeDto createEmployee(@RequestBody EmployeeDto inputEmployee)
   {
      return employeeService.createEmployee(inputEmployee);
   }

//   @PutMapping()
//    public String putEmployee()
//    {
//        return "Hello from PUT";
//    }

    @GetMapping()
    public ResponseEntity<List<EmployeeDto>> getAllEmployees()
    {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PutMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@RequestBody EmployeeDto employeeDto, @PathVariable Long employeeId)
    {
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId,employeeDto));
    }

    @DeleteMapping(path = "{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById( @PathVariable Long employeeId)
    {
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

}
