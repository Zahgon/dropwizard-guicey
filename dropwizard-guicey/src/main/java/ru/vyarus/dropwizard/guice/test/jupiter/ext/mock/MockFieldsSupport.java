package ru.vyarus.dropwizard.guice.test.jupiter.ext.mock;

import com.google.common.base.Preconditions;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.mockito.Mockito;
import org.mockito.internal.util.MockUtil;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.mock.MocksHook;
import ru.vyarus.dropwizard.guice.test.util.PrintUtils;
import ru.vyarus.dropwizard.guice.test.util.TestSetupUtils;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * {@link ru.vyarus.dropwizard.guice.test.jupiter.ext.mock.MockBean} test fields support implementation.
 * <p>
 * Annotated fields resolved in time of guicey extension initialization (beforeAll or beforeEach).
 * Register override bindings for provided mock instances (manual or created automatically).
 * See debug report to be sure what value was actually used: manual or automatic (field might be assigned too late).
 * <p>
 * In beforeAll injects static values, in beforeEach inject both (in case if beforeAll wasn't called).
 * Calls mocks reset after each test.
 *
 * @author Vyacheslav Rusakov
 * @since 10.02.2025
 */
public class MockFieldsSupport extends AnnotatedTestFieldSetup<MockBean, Object> {

    private static final String TEST_MOCK_FIELDS = "TEST_MOCK_FIELDS";

    private static final String FIELD_MOCK = "FIELD_MOCK";

    private final MocksHook hook = new MocksHook();

    /**
     * Create support.
     */
    public MockFieldsSupport() {
        super(MockBean.class, Object.class, TEST_MOCK_FIELDS);
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<MockBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected <K> void initializeField(final AnnotatedField<MockBean, Object> field, final Object userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<MockBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object injectFieldValue(final EventContext context, final AnnotatedField<MockBean, Object> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void report(final EventContext context, final List<AnnotatedField<MockBean, Object>> annotatedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<MockBean, Object> field, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void afterTest(final EventContext context, final AnnotatedField<MockBean, Object> field, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
