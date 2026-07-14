package com.example.SpringBootWebTutorialApplication.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeIntegerValidator implements ConstraintValidator<PrimeIntegerValidation,Integer>
{

    @Override
    public boolean isValid(Integer inputInt, ConstraintValidatorContext context)
    {
        int count = 0;

        for(int i = 1 ; i<=inputInt;i++)
        {
            if(inputInt%i==0)
                count++;
        }

        if(count==2)
            return true;
        return false;
    }
}
