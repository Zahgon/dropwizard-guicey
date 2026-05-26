package ru.vyarus.dropwizard.guice.examples.repository;

import ru.vyarus.dropwizard.guice.examples.model.IdEntity;
import ru.vyarus.guicey.jdbi3.tx.InTransaction;
import java.util.ConcurrentModificationException;

/**
 * @param <T> entity type
 * @author Vyacheslav Rusakov
 * @since 01.11.2018
 */
public interface Crud<T extends IdEntity> {

    @InTransaction
    default T save(final T entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long insert(T entry);

    int update(T entry);
}
