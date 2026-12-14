package com.example.demo.validators;

import com.example.demo.domain.Part;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class PartBoundsValidator implements ConstraintValidator<ValidPartBounds, Part> {

    @Override
    public boolean isValid(Part p, ConstraintValidatorContext ctx) {
        if (p == null) return true;

        Integer inv = p.getInv() == null ? 0 : p.getInv();
        Integer min = p.getMinInv() == null ? 0 : p.getMinInv();
        Integer max = p.getMaxInv() == null ? Integer.MAX_VALUE : p.getMaxInv();

        if (min > max) {
            return reject(ctx, "Min cannot exceed Max.");
        }
        if (inv < min) {
            return reject(ctx, "Inventory cannot be below Min.");
        }
        if (inv > max) {
            return reject(ctx, "Inventory cannot exceed Max.");
        }
        return true;
    }

    private boolean reject(ConstraintValidatorContext ctx, String msg) {
        ctx.disableDefaultConstraintViolation();
        ctx.buildConstraintViolationWithTemplate(msg).addConstraintViolation();
        return false;
    }
}
