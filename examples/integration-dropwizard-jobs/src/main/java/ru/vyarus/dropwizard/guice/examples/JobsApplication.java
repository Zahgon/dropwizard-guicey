package ru.vyarus.dropwizard.guice.examples;

import com.codahale.metrics.SharedMetricRegistries;
import io.dropwizard.core.Application;
import io.dropwizard.jobs.Job;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.GuiceBundle;

/**
 * @author Vyacheslav Rusakov
 * @since 11.03.2018
 */
public class JobsApplication extends Application<JobsAppConfiguration> {

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(Bootstrap<JobsAppConfiguration> bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(JobsAppConfiguration configuration, Environment environment) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
