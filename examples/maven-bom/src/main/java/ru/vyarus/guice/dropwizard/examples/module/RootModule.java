package ru.vyarus.guice.dropwizard.examples.module;

import ru.vyarus.dropwizard.guice.module.support.DropwizardAwareModule;
import ru.vyarus.guice.dropwizard.examples.SampleConfiguration;

/**
 * @author Vyacheslav Rusakov
 * @since 03.07.2023
 */
public class RootModule extends DropwizardAwareModule<SampleConfiguration> {

    @Override
    protected void configure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
