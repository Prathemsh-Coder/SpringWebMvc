package com.example.SpringBootWebTutorialApplication.dto;

import com.example.SpringBootWebTutorialApplication.annotations.EmployeeRoleValidation;
import com.example.SpringBootWebTutorialApplication.annotations.PrimeIntegerValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto
{
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 3 ,max = 10,message = "Number of characters in name should be in range:[3,10]")
    private String name;

    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",message = "Enter a valid email")
    @Email(message = "Email should be valid ")
    private String email;

    @NotNull(message = "age is required")
    @Max(value = 80, message = "age should not be greater than 80")
    @Min(value=20,message = "age should not be less than 20")
    private int age;

   // @Pattern(regexp = "^(ADMIN|USER)$")
    @EmployeeRoleValidation()
    @NotBlank(message = "role is required")
    private  String role;

    @PastOrPresent(message = "date of dateofjoining can not be in the future")
    private LocalDate dateOfJoining;

    @JsonProperty("isActive")
    private Boolean  isActive;

    @NotNull(message = "salary not be negetive")
    @Positive(message = "salary must be positive")
    @Digits(integer = 6,fraction =2,message = "The salary can be only in the form XXXXXX.YY")
    private Double salary;

//    @NotNull
//    @PrimeIntegerValidation
//    private Integer isprime;


}
