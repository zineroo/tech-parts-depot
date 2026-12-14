package com.example.demo.validators;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EnufPartsValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEnufParts {
    String message() default "Invalid product/parts relationship.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
