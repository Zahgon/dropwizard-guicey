package ru.vyarus.dropwizard.guice.examples;

import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.examples.rest.MyResource;

/**
 * Autoconfig mode sample application.
 *
 * @author Vyacheslav Rusakov
 * @since 27.01.2016
 */
public class ExtensionsDemoApplication extends Application<Configuration> {

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(Bootstrap<Configuration> bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(Configuration configuration, Environment environment) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
