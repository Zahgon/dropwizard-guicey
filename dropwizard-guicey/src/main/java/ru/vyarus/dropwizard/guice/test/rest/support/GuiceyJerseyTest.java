package ru.vyarus.dropwizard.guice.test.rest.support;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.dropwizard.core.setup.Environment;
import org.glassfish.jersey.client.ClientConfig;
import org.glassfish.jersey.client.ClientProperties;
import org.glassfish.jersey.client.HttpUrlConnectorProvider;
import org.glassfish.jersey.internal.ServiceFinder;
import org.glassfish.jersey.logging.LoggingFeature;
import org.glassfish.jersey.test.DeploymentContext;
import org.glassfish.jersey.test.JerseyTest;
import org.glassfish.jersey.test.ServletDeploymentContext;
import org.glassfish.jersey.test.TestProperties;
import org.glassfish.jersey.test.inmemory.InMemoryTestContainerFactory;
import org.glassfish.jersey.test.spi.TestContainerFactory;
import ru.vyarus.dropwizard.guice.test.client.DefaultTestClientFactory;
import ru.vyarus.dropwizard.guice.test.client.util.MultipartCheck;
import ru.vyarus.dropwizard.guice.test.rest.TestContainerPolicy;
import java.net.URI;
import java.util.logging.Level;
import java.util.stream.StreamSupport;

/**
 * Jersey rest stubs implementation (based on {@link org.glassfish.jersey.test.JerseyTest}).
 * Configures:
 * <ul>
 * <li>Random port
 * <li>Requests logging
 * <li>Enables restricted headers and method workaround (for url connection)
 * <li>Set default timeouts to avoid infinite calls
 * <li>Enable multipart support (if available in classpath)
 * </ul>
 * <p>
 * Application deployment context used (same as in normal dropwizard application). Guicey disables not wanted
 * extensions, if required.
 * <p>
 * Assume 2 possible containers: in-memory (may not support some rest features) and grizzly.
 * By default, should delegate container selection to {@link org.glassfish.jersey.test.JerseyTest}, which
 * selects grizzly, if available or use in-memory. Also, supports custom system property.
 *
 * @author Vyacheslav Rusakov
 * @since 25.02.2025
 */
public class GuiceyJerseyTest extends JerseyTest {

    private static Environment environment;

    private static TestContainerPolicy policy;

    private final boolean logRequests;

    /**
     * Create jersey test.
     * NOTE Environment can't be used in constructor directly due to configureDeployment() override
     *
     * @param logRequests true to log requests and responses
     */
    protected GuiceyJerseyTest(final boolean logRequests) {
        this.logRequests = logRequests;
        // allow restricted headers by default
        // https://eclipse-ee4j.github.io/jersey.github.io/documentation/latest/client.html#d0e5292
        System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
    }

    /**
     * @param environment environment
     * @param policy      container policy
     * @param logRequests log requests and responses
     * @return jersey test instance
     */
    @SuppressFBWarnings("EI_EXPOSE_STATIC_REP2")
    public static GuiceyJerseyTest create(final Environment environment, final TestContainerPolicy policy, final boolean logRequests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.ExhaustiveSwitchHasDefault")
    public TestContainerFactory getTestContainerFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected URI getBaseUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DeploymentContext configureDeployment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void configureClient(final ClientConfig clientConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
