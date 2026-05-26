package ru.vyarus.dropwizard.guice.module.installer.feature.web.listener;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Multimap;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.Reporter;
import jakarta.servlet.ServletContextAttributeListener;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.ServletRequestAttributeListener;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionIdListener;
import jakarta.servlet.http.HttpSessionListener;
import java.util.EventListener;
import java.util.Map;

/**
 * Special reporter to build web listeners report.
 *
 * @author Vyacheslav Rusakov
 * @since 09.08.2016
 */
public class ListenerReporter extends Reporter {

    private static final Map<Class<? extends EventListener>, String> DESCRIPTORS = ImmutableMap.<Class<? extends EventListener>, String>builder().put(ServletContextListener.class, "Context").put(ServletContextAttributeListener.class, "Context attribute").put(ServletRequestListener.class, "Request").put(ServletRequestAttributeListener.class, "Request attribute").put(HttpSessionListener.class, "Session").put(HttpSessionAttributeListener.class, "Session attribute").put(HttpSessionIdListener.class, "Session id").build();

    private final Multimap<String, String> prerender = HashMultimap.create();

    /**
     * Create reporter.
     */
    public ListenerReporter() {
        super(WebListenerInstaller.class, "web listeners = ");
    }

    /**
     * Listener installed.
     *
     * @param type           listener type
     * @param contextMarkers context markers
     */
    @SuppressWarnings("unchecked")
    public void listener(final Class<? extends EventListener> type, final String contextMarkers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void report() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
