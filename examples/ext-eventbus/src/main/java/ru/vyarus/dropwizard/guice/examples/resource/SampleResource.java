package ru.vyarus.dropwizard.guice.examples.resource;

import com.google.common.eventbus.EventBus;
import ru.vyarus.dropwizard.guice.examples.event.BarEvent;
import ru.vyarus.dropwizard.guice.examples.event.FooEvent;
import ru.vyarus.dropwizard.guice.examples.service.EventListener;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * @author Vyacheslav Rusakov
 * @since 07.03.2017
 */
@Path("/sample")
@Produces(MediaType.APPLICATION_JSON)
public class SampleResource {

    @Inject
    private EventBus bus;

    @Inject
    private EventListener listener;

    @GET
    @Path("/foo")
    public int foo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GET
    @Path("/bar")
    public int bar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GET
    @Path("/stats")
    @Produces(MediaType.TEXT_PLAIN)
    public String base() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
