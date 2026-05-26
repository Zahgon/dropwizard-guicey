package ru.vyarus.dropwizard.guice.test.client;

import io.dropwizard.jersey.jackson.JacksonFeature;
import io.dropwizard.testing.DropwizardTestSupport;
import jakarta.ws.rs.core.Feature;
import org.glassfish.jersey.client.ClientProperties;
import org.glassfish.jersey.client.HttpUrlConnectorProvider;
import org.glassfish.jersey.client.JerseyClient;
import org.glassfish.jersey.client.JerseyClientBuilder;
import org.glassfish.jersey.logging.LoggingFeature;
import ru.vyarus.dropwizard.guice.test.ClientSupport;
import ru.vyarus.dropwizard.guice.test.client.util.MultipartCheck;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Default client factory for {@link ru.vyarus.dropwizard.guice.test.ClientSupport}. Enables INFO logging of
 * all requests and responses into {@link ru.vyarus.dropwizard.guice.test.ClientSupport} logger.
 * Auto register multipart feature if it's available in classpath (through dropwizard-froms).
 * <p>
 * By default, log all requests and responses into system out (console). This could be disabled with
 * {@link #disableConsoleLog()} method (system property).
 * <p>
 * NOTE: default {@link org.glassfish.jersey.client.HttpUrlConnectorProvider} does not support PATCH method on
 * jdk > 16 (requires additional --add-opens). To workaround it, use apache or connection provider.
 * <p>
 * If client customization is required, extend this class and override
 * {@link #configure(org.glassfish.jersey.client.JerseyClientBuilder,
 * io.dropwizard.testing.DropwizardTestSupport)} method.
 *
 * @author Vyacheslav Rusakov
 * @see ru.vyarus.dropwizard.guice.test.client.ApacheTestClientFactory
 * @since 15.11.2023
 */
public class DefaultTestClientFactory implements TestClientFactory {

    /**
     * System property name used to disable direct console logs.
     */
    public static final String USE_LOGGER = "USE_LOGGER_FOR_CLIENT";

    /**
     * Disable client logs into system out. Instead, logs would go into
     * {@link ru.vyarus.dropwizard.guice.test.ClientSupport} logger.
     */
    public static void disableConsoleLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable client logs into system out. Could be used to revert {@link #disableConsoleLog()} action.
     */
    public static void enableConsoleLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JerseyClient create(final DropwizardTestSupport<?> support) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure logging feature.
     *
     * @return logging feature
     */
    protected Feature createLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Provides the ability to customize default client in extending class.
     *
     * @param builder client builder (pre-configured)
     * @param support dropwizard support instance (for accessing environment and configuration)
     */
    protected void configure(final JerseyClientBuilder builder, final DropwizardTestSupport<?> support) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * "Hacked" logger to print everything directly into system out. This is required because in tests (almost
     * certainly) logging would not be properly configured and so messages would be "invisible".
     */
    @SuppressWarnings("PMD.SystemPrintln")
    public static class ConsoleLogger extends Logger {

        /**
         * Create a console logger.
         */
        public ConsoleLogger() {
            super(ClientSupport.class.getName(), null);
        }

        @Override
        public boolean isLoggable(final Level level) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void log(final Level level, final String msg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
