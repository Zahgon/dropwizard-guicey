package ru.vyarus.guice.examples.ui.person;

import ru.vyarus.guice.examples.dao.PersonDao;
import ru.vyarus.guicey.gsp.views.template.Template;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * @author Vyacheslav Rusakov
 * @since 23.10.2019
 */
// Path starts with application name
@Path("/app/person/")
@Produces(MediaType.TEXT_HTML)
// Important marker
@Template
public class PersonPage {

    @Inject
    private PersonDao dao;

    @GET
    @Path("/")
    public PersonView getMaster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GET
    @Path("/{id}")
    public PersonView getPerson(@PathParam("id") Integer id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
