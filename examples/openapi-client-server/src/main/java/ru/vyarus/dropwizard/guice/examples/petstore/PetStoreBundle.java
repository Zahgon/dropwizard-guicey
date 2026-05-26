package ru.vyarus.dropwizard.guice.examples.petstore;

import org.glassfish.jersey.CommonProperties;
import ru.vyarus.dropwizard.guice.examples.ExampleConfig;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyEnvironment;

/**
 * @author Vyacheslav Rusakov
 * @since 07.05.2025
 */
public class PetStoreBundle implements GuiceyBundle {

    @Override
    public void run(GuiceyEnvironment environment) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
