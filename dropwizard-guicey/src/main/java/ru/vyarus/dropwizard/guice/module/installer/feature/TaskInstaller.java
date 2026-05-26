package ru.vyarus.dropwizard.guice.module.installer.feature;

import io.dropwizard.servlets.tasks.Task;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;
import ru.vyarus.dropwizard.guice.module.installer.install.InstanceInstaller;
import ru.vyarus.dropwizard.guice.module.installer.order.Order;
import ru.vyarus.dropwizard.guice.module.installer.util.FeatureUtils;
import java.util.Collections;
import java.util.List;

/**
 * Dropwizard tasks installer.
 * Looks for classes extending {@code io.dropwizard.servlets.tasks.Task} and register in environment.
 *
 * @author Vyacheslav Rusakov
 * @since 01.09.2014
 */
@Order(70)
public class TaskInstaller implements FeatureInstaller, InstanceInstaller<Task> {

    @Override
    public boolean matches(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void install(final Environment environment, final Task instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void report() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getRecognizableSigns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
