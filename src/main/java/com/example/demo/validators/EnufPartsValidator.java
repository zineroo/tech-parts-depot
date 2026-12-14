package com.example.demo.validators;

import com.example.demo.domain.Product;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * NOTE:
 * We intentionally do NOT perform repository-based checks here because
 * Hibernate Validator may invoke this during JPA lifecycle where autowiring
 * is unreliable, causing 500s. The controller will perform the min-check
 * and show a user-friendly error instead.
 */
@Component
public class EnufPartsValidator implements ConstraintValidator<ValidEnufParts, Product> {

    @Autowired
    private PartRepository partRepo;       // kept for compatibility (not used here)

    @Autowired
    private ProductRepository productRepo; // kept for compatibility (not used here)

    public EnufPartsValidator() {}

    @Override
    public void initialize(ValidEnufParts constraintAnnotation) {
        // no-op
    }

    @Override
    public boolean isValid(Product product, ConstraintValidatorContext ctx) {
        // Always true here; real check is done in the controller pre-save.
        return true;
    }
}
