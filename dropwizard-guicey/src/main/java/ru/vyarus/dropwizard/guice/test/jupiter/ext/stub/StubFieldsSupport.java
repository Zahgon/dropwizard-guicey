package ru.vyarus.dropwizard.guice.test.jupiter.ext.stub;

import org.junit.jupiter.api.extension.ExtensionContext;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.stub.StubLifecycle;
import ru.vyarus.dropwizard.guice.test.stub.StubsHook;
import java.util.List;

/**
 * {@link ru.vyarus.dropwizard.guice.test.jupiter.ext.stub.StubBean} test fields support implementation.
 * <p>
 * Annotated fields resolved in time of guicey extension initialization (beforeAll or beforeEach).
 * Register override bindings for provided stubs (singletons!). Stub instances created by guice (to be able to use
 * injections inside it). If stub field is initialized manually - this value would be bound into guice context
 * (see debug report to be sure what value was actually used - field might be assigned too late).
 * <p>
 * In beforeAll injects static values, in beforeEach inject both (in case if beforeAll wasn't called).
 * <p>
 * For stub objects, implementing {@link ru.vyarus.dropwizard.guice.test.stub.StubLifecycle} before and
 * after methods called on beforeEach and afterEach to perform cleanups.
 *
 * @author Vyacheslav Rusakov
 * @since 07.02.2025
 */
public class StubFieldsSupport extends AnnotatedTestFieldSetup<StubBean, Object> {

    // test context storage key for resolved fields
    private static final String TEST_STUB_FIELDS = "TEST_STUB_FIELDS";

    private final StubsHook hook = new StubsHook();

    /**
     * Create support.
     */
    public StubFieldsSupport() {
        super(StubBean.class, Object.class, TEST_STUB_FIELDS);
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<StubBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected <K> void initializeField(final AnnotatedField<StubBean, Object> field, final Object userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<StubBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object injectFieldValue(final EventContext context, final AnnotatedField<StubBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void report(final EventContext context, final List<AnnotatedField<StubBean, Object>> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<StubBean, Object> field, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void afterTest(final EventContext context, final AnnotatedField<StubBean, Object> field, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
