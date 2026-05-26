package ru.vyarus.guicey.gsp.app.rest.support;

import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.Provider;
import org.glassfish.jersey.message.internal.HeaderValueException;
import org.glassfish.jersey.server.monitoring.RequestEvent;
import org.glassfish.jersey.spi.ExtendedExceptionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.module.installer.feature.jersey.JerseyManaged;
import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;
import ru.vyarus.guicey.gsp.app.filter.redirect.ErrorRedirect;
import ru.vyarus.guicey.gsp.app.filter.redirect.TemplateRedirect;
import ru.vyarus.guicey.gsp.views.template.ErrorTemplateView;
import ru.vyarus.guicey.gsp.views.template.TemplateContext;
import ru.vyarus.guicey.gsp.views.template.TemplateNotFoundException;
import ru.vyarus.guicey.gsp.views.template.TemplateView;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Locale;

/**
 * {@code NotFoundException} thrown by jersey when matching rest path not found. Exception mapper detects it
 * and if it is template call tries to render template directly instead.
 * <p>
 * Handler is applied to all rest, but as its an extended mapper, it will not influence normal rest calls.
 * <p>
 * NOTE: application may declare different exception mapper for {@link NotFoundException} and so it may
 * override this mapper. It is highly unlikely, but still could happen.
 * <p>
 * Another drawback is template rendering errors will be unreachable for default dropwizard exception mapper
 * ({@link io.dropwizard.jersey.errors.IllegalStateExceptionMapper} which logs all rest exceptions. But
 * this is compensated by direct exception error logging.
 *
 * @author Vyacheslav Rusakov
 * @since 06.12.2019
 */
@Provider
// because for guice managed bean original UriInfo returned even after error redirect
@JerseyManaged
public class DirectTemplateExceptionMapper implements ExtendedExceptionMapper<NotFoundException> {

    private final Logger logger = LoggerFactory.getLogger(DirectTemplateExceptionMapper.class);

    @Inject
    private jakarta.inject.Provider<UriInfo> info;

    @Inject
    private jakarta.inject.Provider<HttpHeaders> headers;

    @Override
    public boolean isMappable(final NotFoundException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response toResponse(final NotFoundException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Exception event first will be caught by listener, and it must not handle it initially. Then this exception
     * mapper (which should be chosen as the closest match) will render direct template. If template rendering fails
     * then exception will be redirected directly to error mapper. If it was already error rendering then 404 or
     * 500 will be returned directly.
     * <p>
     * As a side effect, template rendering errors will be impossible to intercept with custom exception mappers.
     *
     * @param event exception event
     * @return true if exception mapper will handle exception (render direct template), false otherwise
     */
    @SuppressWarnings("checkstyle:BooleanExpressionComplexity")
    protected static boolean canHandle(final RequestEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isDirectTemplateRequest() {
        final TemplateContext context = TemplateRedirect.templateContext();
        return context != null && context.isDirectTemplate();
    }

    private Response renderTemplate(final String path) throws Exception {
        final TemplateView model = ErrorRedirect.hasContextError() ? new ErrorTemplateView(path) : new TemplateView(path);
        final TemplateContext context = TemplateRedirect.templateContext();
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        // important to trigger render here to correctly handle exceptions
        context.getDirectTemplateRenderer().render(model, detectLocale(), out);
        return Response.ok(out.toByteArray()).// for the majority of cases it would be html, for custom resource templates (css, json, etc.)
        // use custom view mappings where exact type could be declared
        type(MediaType.TEXT_HTML_TYPE).build();
    }

    /**
     * Copied from io.dropwizard.views.common.ViewMessageBodyWriter.
     *
     * @return detected locale
     */
    @SuppressWarnings("PMD.PreserveStackTrace")
    protected Locale detectLocale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
