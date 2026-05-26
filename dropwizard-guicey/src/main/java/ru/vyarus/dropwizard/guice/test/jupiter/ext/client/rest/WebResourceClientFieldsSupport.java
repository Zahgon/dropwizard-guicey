package ru.vyarus.dropwizard.guice.test.jupiter.ext.client.rest;

import org.junit.jupiter.api.extension.ExtensionContext;
import ru.vyarus.dropwizard.guice.test.client.ResourceClient;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.rest.RestStubFieldsSupport;
import java.util.List;

/**
 * {@link ru.vyarus.dropwizard.guice.test.jupiter.ext.client.rest.WebResourceClient} field support implementation.
 * <p>
 * Works with both integration tests and stubs rest.
 *
 * @author Vyacheslav Rusakov
 * @since 17.10.2025
 */
public class WebResourceClientFieldsSupport extends AnnotatedTestFieldSetup<WebResourceClient, ResourceClient> {

    private static final String TEST_REST_CLIENT_FIELDS = "TEST_REST_CLIENT_FIELDS";

    /**
     * Create resource client fields support.
     */
    public WebResourceClientFieldsSupport() {
        super(WebResourceClient.class, ResourceClient.class, TEST_REST_CLIENT_FIELDS);
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<WebResourceClient, ResourceClient> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K> void initializeField(final AnnotatedField<WebResourceClient, ResourceClient> field, final ResourceClient userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<WebResourceClient, ResourceClient> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ResourceClient injectFieldValue(final EventContext context, final AnnotatedField<WebResourceClient, ResourceClient> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void report(final EventContext context, final List<AnnotatedField<WebResourceClient, ResourceClient>> annotatedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<WebResourceClient, ResourceClient> field, final ResourceClient value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void afterTest(final EventContext context, final AnnotatedField<WebResourceClient, ResourceClient> field, final ResourceClient value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
