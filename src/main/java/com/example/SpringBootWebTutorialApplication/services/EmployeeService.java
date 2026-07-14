package com.example.SpringBootWebTutorialApplication.services;

import com.example.SpringBootWebTutorialApplication.dto.EmployeeDto;
import com.example.SpringBootWebTutorialApplication.entities.EmployeeEntity;
import com.example.SpringBootWebTutorialApplication.exceptions.ResourceNotFoundException;
import com.example.SpringBootWebTutorialApplication.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService
{



    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;


    public EmployeeService(ModelMapper modelMapper, EmployeeRepository employeeRepository) {
        this.modelMapper = modelMapper;
        this.employeeRepository = employeeRepository;
    }

    public EmployeeDto getEmployeeById(Long employeeID)
    {
      Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(employeeID);
        return modelMapper.map(employeeEntity,EmployeeDto.class);
    }

    public EmployeeDto createEmployee(EmployeeDto inputEmployee)
    {
        // log something and check security
        EmployeeEntity toSaveEntity = modelMapper.map(inputEmployee,EmployeeEntity.class);
        java.util.Optional<EmployeeEntity> employeeEntity= Optional.of(employeeRepository.save(toSaveEntity));
        return modelMapper.map(employeeEntity,EmployeeDto.class);
    }

    public List<EmployeeDto> getAllEmployees()
    {
           List<EmployeeEntity> employeeEntities = employeeRepository.findAll();

       return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity,EmployeeDto.class))
                .collect(Collectors.toList());

    }

    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto employeeDto) throws ResourceNotFoundException {
//        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId)
//                .orElseThrow(() -> new RuntimeException("Employee not found"));


    boolean isexits = employeeRepository.existsById(employeeId);
    if(!isexits)
        throw new ResourceNotFoundException("Employee Not Found to be Update with id:"+employeeId);

     EmployeeEntity employeeEntity = modelMapper.map(employeeDto,EmployeeEntity.class);
     employeeEntity.setId(employeeId);
     EmployeeEntity savedEmployeeEntity =employeeRepository.save(employeeEntity);

     return modelMapper.map(savedEmployeeEntity,EmployeeDto.class);

    }

    public boolean deleteEmployeeById(Long employeeId)
    {
        try {
            boolean exists=employeeRepository.existsById(employeeId);
            if(!exists)
                throw new ResourceNotFoundException("Employee Not Found to be Delete with id:"+employeeId);;
             employeeRepository.deleteById(employeeId);
             return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public EmployeeDto updatePartialEmployeeById(Long employeeId, Map<String, Object> updates)
    {
       try
       {
           boolean exists=employeeRepository.existsById(employeeId);
           if(!exists)
               return null;
           EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();
           updates.forEach((field,value)->{
              Field fieldtobeupdated = ReflectionUtils.getRequiredField(EmployeeEntity.class,field);
              fieldtobeupdated.setAccessible(true);
              ReflectionUtils.setField(fieldtobeupdated,employeeEntity,value);

           });

           EmployeeEntity updatedEmployeeEntity = employeeRepository.save(employeeEntity);
           return modelMapper.map(updatedEmployeeEntity,EmployeeDto.class);
       } catch (Exception e) {
           throw new RuntimeException(e);
       }

    }


}
