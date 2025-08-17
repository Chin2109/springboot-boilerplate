package com.example.gamestore.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static java.util.Objects.isNull;

public class DobValidator implements ConstraintValidator<DobConstraint, LocalDate> {
    //ctrl + I: hiện list cần implement
    private int minAge;

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        if (isNull(value))
            return false;

        long age = ChronoUnit.YEARS.between(value, LocalDate.now());
        return age >= minAge;
    }

    @Override
    public void initialize(DobConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
        minAge = constraintAnnotation.minAge();
    }
}
