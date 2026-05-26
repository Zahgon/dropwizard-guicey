package ru.vyarus.dropwizard.guice.examples;

import com.google.inject.AbstractModule;
import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.examples.rest.MyResource;
import ru.vyarus.dropwizard.guice.examples.rest.MyResourceFromBinding;
import ru.vyarus.dropwizard.guice.examples.rest.scan.MyResourceFromScan;

/**
 * @author Vyacheslav Rusakov
 * @since 30.12.2019
 */
public class ExtensionsClashApplication extends Application<Configuration> {

    @Override
    public void initialize(Bootstrap<Configuration> bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(Configuration configuration, Environment environment) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
