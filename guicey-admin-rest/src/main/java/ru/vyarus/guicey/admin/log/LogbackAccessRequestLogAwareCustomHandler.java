package ru.vyarus.guicey.admin.log;

import org.eclipse.jetty.ee10.servlet.ServletContextRequest;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.internal.HttpChannelState;
import org.eclipse.jetty.util.Callback;
import ru.vyarus.guicey.admin.rest.AdminRestServlet;

/**
 * This is almost a copy of {@link io.dropwizard.request.logging.LogbackAccessRequestLogAwareHandler} registered
 * in the main context. This handler is required to prepare a correct request instance for logger
 * (see {@code channelRequest.setLoggedRequest} line). Without handler,
 * {@link io.dropwizard.request.logging.LogbackAccessRequestLog} will fail with error.
 * <p>
 * In admin context, request log is not registered, but admin servlet calls main context and so invokes
 * request logger. To avoid exceptions, we need to prepare logger request inside admin context, but only for
 * rest emulation servlet.
 * <p>
 * Pay attention: admin rest requests are logged the same way as usual rest requests!
 *
 * @author Vyacheslav Rusakov
 * @since 17.09.2024
 */
public class LogbackAccessRequestLogAwareCustomHandler extends Handler.Wrapper {

    @Override
    public boolean handle(final Request request, final Response response, final Callback callback) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
