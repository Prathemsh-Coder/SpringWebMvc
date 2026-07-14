package com.example.SpringBootWebTutorialApplication.annotations;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {PrimeIntegerValidator.class})
public @interface PrimeIntegerValidation
{
    String message() default "Number must be a prime number";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
