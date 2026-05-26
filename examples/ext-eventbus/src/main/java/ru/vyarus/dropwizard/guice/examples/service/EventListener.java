package ru.vyarus.dropwizard.guice.examples.service;

import com.google.common.eventbus.Subscribe;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.examples.event.BarEvent;
import ru.vyarus.dropwizard.guice.examples.event.BaseEvent;
import ru.vyarus.dropwizard.guice.examples.event.FooEvent;

/**
 * @author Vyacheslav Rusakov
 * @since 07.03.2017
 */
public class EventListener {

    private Logger logger = LoggerFactory.getLogger(EventListener.class);

    private int base;

    private int foo;

    private int bar;

    @Subscribe
    public void foo(FooEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Subscribe
    public void bar(BarEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Subscribe
    public void base(BaseEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBaseCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFooCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBarCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
