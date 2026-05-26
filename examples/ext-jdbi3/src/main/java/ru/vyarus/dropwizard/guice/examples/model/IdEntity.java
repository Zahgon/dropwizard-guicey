package ru.vyarus.dropwizard.guice.examples.model;

/**
 * @author Vyacheslav Rusakov
 * @since 01.11.2018
 */
public abstract class IdEntity {

    private long id;

    // for optlock mechanism usage see Crud.java (repository base)
    private Integer version;

    public long getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(Integer version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
