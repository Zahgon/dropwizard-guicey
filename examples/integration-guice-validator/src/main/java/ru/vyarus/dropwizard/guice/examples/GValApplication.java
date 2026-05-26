package ru.vyarus.dropwizard.guice.examples;

import com.google.inject.matcher.Matchers;
import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.injector.lookup.InjectorLookup;
import ru.vyarus.guice.validator.ValidationModule;
import jakarta.validation.Validator;
import jakarta.ws.rs.Path;

/**
 * Guice-validator integration sample application.
 *
 * @author Vyacheslav Rusakov
 * @since 12.01.2018
 */
public class GValApplication extends Application<Configuration> {

    @Override
    public void initialize(Bootstrap<Configuration> bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(Configuration configuration, Environment environment) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
