package ru.vyarus.dropwizard.guice.test.jupiter.ext.log;

import com.google.common.base.Preconditions;
import org.junit.jupiter.api.extension.ExtensionContext;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.log.RecordLogsHook;
import ru.vyarus.dropwizard.guice.test.log.RecordedLogs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * {@link ru.vyarus.dropwizard.guice.test.jupiter.ext.log.RecordLogs} test fields support implementation.
 * <p>
 * Applies custom appenders into required logback loggers. If required, lower loggers level (to receive all required
 * events). Note that appender applied three times: before application starts, before init (because app creation reset
 * logs) and in dropwizard run phase (because dropwizard would reset loggers during startup).
 * <p>
 * By default, collected logs cleared after each test method.
 *
 * @author Vyacheslav Rusakov
 * @since 26.02.2025
 */
public class LogFieldsSupport extends AnnotatedTestFieldSetup<RecordLogs, RecordedLogs> {

    private static final String TEST_LOGS_FIELDS = "TEST_LOGS_FIELDS";

    private static final String FIELD_RECORDER = "FIELD_RECORDER";

    private final RecordLogsHook hook = new RecordLogsHook();

    /**
     * Create support.
     */
    public LogFieldsSupport() {
        super(RecordLogs.class, RecordedLogs.class, TEST_LOGS_FIELDS);
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<RecordLogs, RecordedLogs> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K> void initializeField(final AnnotatedField<RecordLogs, RecordedLogs> field, final RecordedLogs userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<RecordLogs, RecordedLogs> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RecordedLogs injectFieldValue(final EventContext context, final AnnotatedField<RecordLogs, RecordedLogs> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SystemPrintln")
    protected void report(final EventContext context, final List<AnnotatedField<RecordLogs, RecordedLogs>> annotatedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<RecordLogs, RecordedLogs> field, final RecordedLogs value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void afterTest(final EventContext context, final AnnotatedField<RecordLogs, RecordedLogs> field, final RecordedLogs value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stopped(final EventContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
