package ru.vyarus.dropwizard.guice.test.jupiter.ext.responsemodel;

import com.google.common.base.Preconditions;
import org.junit.jupiter.api.extension.ExtensionContext;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.responsemodel.ModelTracker;
import ru.vyarus.dropwizard.guice.test.responsemodel.ModelInterceptorHook;
import java.util.List;

/**
 * {@link InterceptModel} test fields support implementation.
 * <p>
 * Clears recorded models after each test method.
 *
 * @author Vyacheslav Rusakov
 * @since 05.12.2025
 */
public class ModelFieldsSupport extends AnnotatedTestFieldSetup<InterceptModel, ModelTracker> {

    private static final String TEST_VIEWS_FIELDS = "TEST_VIEWS_FIELDS";

    private ModelInterceptorHook hook;

    /**
     * Create resource model interceptor extension.
     */
    public ModelFieldsSupport() {
        super(InterceptModel.class, ModelTracker.class, TEST_VIEWS_FIELDS);
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<InterceptModel, ModelTracker> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K> void initializeField(final AnnotatedField<InterceptModel, ModelTracker> field, final ModelTracker userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<InterceptModel, ModelTracker> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ModelTracker injectFieldValue(final EventContext context, final AnnotatedField<InterceptModel, ModelTracker> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void report(final EventContext context, final List<AnnotatedField<InterceptModel, ModelTracker>> annotatedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<InterceptModel, ModelTracker> field, final ModelTracker value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void afterTest(final EventContext context, final AnnotatedField<InterceptModel, ModelTracker> field, final ModelTracker value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
