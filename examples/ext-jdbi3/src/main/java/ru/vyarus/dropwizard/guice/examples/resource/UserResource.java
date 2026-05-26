package ru.vyarus.dropwizard.guice.examples.resource;

import com.google.common.base.Preconditions;
import ru.vyarus.dropwizard.guice.examples.model.User;
import ru.vyarus.dropwizard.guice.examples.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import java.util.List;

/**
 * @author Vyacheslav Rusakov
 * @since 01.11.2018
 */
@Path("/users")
@Produces("application/json")
public class UserResource {

    private final UserRepository repository;

    @Inject
    public UserResource(final UserRepository repository) {
        this.repository = repository;
    }

    @POST
    @Path("/")
    public User create(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @PUT
    @Path("/")
    public void update(User user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GET
    @Path("/")
    public List<User> findAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
