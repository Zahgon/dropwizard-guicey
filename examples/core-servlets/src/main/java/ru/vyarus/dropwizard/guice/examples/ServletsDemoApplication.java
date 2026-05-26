package ru.vyarus.dropwizard.guice.examples;

import com.google.inject.servlet.ServletModule;
import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.examples.web.*;
import ru.vyarus.dropwizard.guice.examples.web.guice.GuiceFilter;
import ru.vyarus.dropwizard.guice.examples.web.guice.GuiceServlet;

/**
 * @author Vyacheslav Rusakov
 * @since 31.12.2019
 */
public class ServletsDemoApplication extends Application<Configuration> {

    @Override
    public void initialize(Bootstrap<Configuration> bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(Configuration configuration, Environment environment) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
