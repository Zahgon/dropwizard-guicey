package ru.vyarus.dropwizard.guice.examples.service;

import ru.vyarus.dropwizard.guice.examples.validator.CustomCondition;
import ru.vyarus.dropwizard.guice.examples.validator.bean.MyBean;
import jakarta.inject.Singleton;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * Sample service to show validation usage.
 *
 * @author Vyacheslav Rusakov
 * @since 12.01.2018
 */
@Singleton
public class SomeService {

    // use existing jakarta.validation annotation
    public String simpleValidation(@NotNull String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // use custom validator for parameter
    public String customValidationParameter(@CustomCondition String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // use custom validator for return value
    @CustomCondition
    public String customValidationReturn(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // @Valid trigger @MyBeanValid declared on bean
    public void customBeanCheck(@Valid MyBean bean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSomething() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
