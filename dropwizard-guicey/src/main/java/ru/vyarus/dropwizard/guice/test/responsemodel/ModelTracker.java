package ru.vyarus.dropwizard.guice.test.responsemodel;

import ru.vyarus.dropwizard.guice.test.responsemodel.intercept.ResponseInterceptorFilter;
import ru.vyarus.dropwizard.guice.test.responsemodel.model.ResponseModel;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Class provides access for intercepted response models. Collected models could be cleared with {@link #clear()}.
 *
 * @author Vyacheslav Rusakov
 * @since 05.12.2025
 */
public class ModelTracker {

    private final ResponseInterceptorFilter filter;

    /**
     * Creates a tracker instance.
     *
     * @param filter rest filter instance
     */
    public ModelTracker(final ResponseInterceptorFilter filter) {
        this.filter = filter;
    }

    /**
     * @return all intercepted view models
     */
    public List<ResponseModel> getViewModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param resource resource to filter models
     * @return all intercepted models for resource
     */
    public List<ResponseModel> getViewModels(final Class<?> resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return last intercepted model
     */
    public ResponseModel getLastModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param resource target resource
     * @return last intercepted model for resource
     */
    public ResponseModel getLastModel(final Class<?> resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clear all collected models.
     */
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
