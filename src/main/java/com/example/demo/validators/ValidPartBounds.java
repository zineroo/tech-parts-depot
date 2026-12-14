package com.example.demo.validators;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PartBoundsValidator.class)
public @interface ValidPartBounds {
    String message() default "Inventory must be between Min and Max, and Min cannot exceed Max.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
