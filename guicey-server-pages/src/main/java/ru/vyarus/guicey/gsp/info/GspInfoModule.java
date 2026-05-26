package ru.vyarus.guicey.gsp.info;

import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.module.context.SharedConfigurationState;
import ru.vyarus.dropwizard.guice.module.context.unique.item.UniqueModule;
import ru.vyarus.dropwizard.guice.module.support.EnvironmentAwareModule;
import ru.vyarus.guicey.gsp.app.ServerPagesGlobalState;

/**
 * GSP registrations Information module.
 *
 * @author Vyacheslav Rusakov
 * @since 03.12.2019
 */
public class GspInfoModule extends UniqueModule implements EnvironmentAwareModule {

    private Environment environment;

    @Override
    protected void configure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setEnvironment(final Environment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
