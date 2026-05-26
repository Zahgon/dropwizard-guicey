package ru.vyarus.dropwizard.guice.examples.validator;

import ru.vyarus.dropwizard.guice.examples.service.SomeService;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator used for {@link CustomCondition} anotation.
 *
 * @author Vyacheslav Rusakov
 * @since 12.01.2018
 */
public class CustomValidator implements ConstraintValidator<CustomCondition, String> {

    @Inject
    SomeService service;

    @Override
    public void initialize(CustomCondition constraintAnnotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
