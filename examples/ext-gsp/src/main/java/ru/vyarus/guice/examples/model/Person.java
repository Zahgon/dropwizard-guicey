package ru.vyarus.guice.examples.model;

/**
 * @author Vyacheslav Rusakov
 * @since 23.10.2019
 */
public class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
