package ru.vyarus.dropwizard.guice.test.jupiter.ext.spy;

import com.google.common.base.Preconditions;
import com.google.inject.Binding;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.mockito.Mockito;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.InstanceUtils;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.mock.MockBean;
import ru.vyarus.dropwizard.guice.test.spy.SpiesHook;
import ru.vyarus.dropwizard.guice.test.spy.SpyProxy;
import ru.vyarus.dropwizard.guice.test.util.PrintUtils;
import ru.vyarus.dropwizard.guice.test.util.TestSetupUtils;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * {@link ru.vyarus.dropwizard.guice.test.jupiter.ext.spy.SpyBean} test fields support implementation.
 * <p>
 * Annotated fields resolved in time of guicey extension initialization (beforeAll or beforeEach).
 * Register aop interceptor around target service to intercept all calls, and redirect all calls through spy object.
 * This way, real bean becomes spied and still injected everywhere.
 * <p>
 * Manual values are not supported: @MockBean should be used instead.
 * <p>
 * In beforeAll injects static values, in beforeEach inject both (in case if beforeAll wasn't called).
 * Calls spies reset after each test.
 *
 * @author Vyacheslav Rusakov
 * @since 10.02.2025
 */
public class SpyFieldsSupport extends AnnotatedTestFieldSetup<SpyBean, Object> {

    private static final String TEST_SPY_FIELDS = "TEST_SPY_FIELDS";

    private static final String FIELD_SPY = "FIELD_SPY";

    private final SpiesHook hook = new SpiesHook();

    /**
     * Create support.
     */
    public SpyFieldsSupport() {
        super(SpyBean.class, Object.class, TEST_SPY_FIELDS);
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<SpyBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected <K> void initializeField(final AnnotatedField<SpyBean, Object> field, final Object userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<SpyBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object injectFieldValue(final EventContext context, final AnnotatedField<SpyBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void report(final EventContext context, final List<AnnotatedField<SpyBean, Object>> annotatedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<SpyBean, Object> field, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void afterTest(final EventContext context, final AnnotatedField<SpyBean, Object> field, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
