package org.example.bt3;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class WithdrawAmountValidator implements ConstraintValidator<ValidWithdrawAmount, Long> {
    @Override
    public void initialize(ValidWithdrawAmount constraintAnnotation) {
    }

    @Override
    public boolean isValid(Long withdrawAmount, ConstraintValidatorContext context) {
        if (withdrawAmount == null) {
            return true;
        }
        if (withdrawAmount < 50000) {
            return false;
        }
        if (withdrawAmount % 10000 != 0) {
            return false;
        }
        return true;
    }
}