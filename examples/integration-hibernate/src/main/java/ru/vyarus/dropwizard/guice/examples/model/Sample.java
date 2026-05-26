package ru.vyarus.dropwizard.guice.examples.model;

import jakarta.persistence.*;

/**
 * Sample hibernate entity.
 *
 * @author Vyacheslav Rusakov
 * @since 12.06.2016
 */
@Entity
@Table(name = "Sample")
public class Sample {

    @Id
    @GeneratedValue
    private long id;

    @Version
    private long version;

    private String name;

    public Sample() {
    }

    public Sample(String name) {
        this.name = name;
    }

    public long getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(long version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
