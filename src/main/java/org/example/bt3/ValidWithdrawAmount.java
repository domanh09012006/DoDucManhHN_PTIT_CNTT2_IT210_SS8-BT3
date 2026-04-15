package org.example.bt3;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = WithdrawAmountValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidWithdrawAmount {

    String message() default "Số tiền rút phải từ 50.000đ trở lên";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
