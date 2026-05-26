package ru.vyarus.dropwizard.guice.test.client.builder.util;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.InternalServerErrorException;
import jakarta.ws.rs.NotAcceptableException;
import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.NotSupportedException;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.RedirectionException;
import jakarta.ws.rs.ServerErrorException;
import jakarta.ws.rs.ServiceUnavailableException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.client.ResponseProcessingException;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.client.internal.LocalizationMessages;

/**
 * Jersey provides additional exception handling for shortcut executions with response type (like
 * {@code Invocation.Builder#method("GET", SomeClass.class)}). But it is impossible to re-use this logic
 * when {@link jakarta.ws.rs.core.Response} is obtained.
 * <p>
 * This class contain a copy of exceptions logic from
 * {@link org.glassfish.jersey.client.JerseyInvocation#translate(
 * org.glassfish.jersey.client.ClientResponse, org.glassfish.jersey.process.internal.RequestScope, Class)}.
 *
 * @author Vyacheslav Rusakov
 * @since 19.09.2025
 */
@SuppressWarnings({ "checkstyle:ClassDataAbstractionCoupling", "checkstyle:CyclomaticComplexity" })
public final class JerseyExceptionHandling {

    private JerseyExceptionHandling() {
    }

    /**
     * Throw custom exception for not successful response (not 2xx). The exception would be the same as with
     * direct value call like {@code Invocation.Builder#method("GET", SomeClass.class)}.
     *
     * @param response response to check and theow exceptions.
     * @throws ProcessingException for not successful request
     */
    public static void throwIfNotSuccess(final Response response) throws ProcessingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert response to the exception. Assumed failed response object.
     *
     * @param response response
     * @return specialized exception (according to response status)
     */
    public static ProcessingException convertToException(final Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static WebApplicationException createExceptionForFamily(final Response response, final Response.Status.Family statusFamily) {
        return switch(statusFamily) {
            case REDIRECTION ->
                new RedirectionException(response);
            case CLIENT_ERROR ->
                new ClientErrorException(response);
            case SERVER_ERROR ->
                new ServerErrorException(response);
            default ->
                new WebApplicationException(response);
        };
    }
}
