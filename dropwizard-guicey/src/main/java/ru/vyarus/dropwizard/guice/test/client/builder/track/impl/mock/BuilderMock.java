package ru.vyarus.dropwizard.guice.test.client.builder.track.impl.mock;

import jakarta.ws.rs.client.AsyncInvoker;
import jakarta.ws.rs.client.CompletionStageRxInvoker;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.RxInvoker;
import jakarta.ws.rs.core.CacheControl;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.core.Response;
import java.util.Locale;

/**
 * {@link jakarta.ws.rs.client.Invocation.Builder} mock object. Used to track configuration correctness in
 * {@link ru.vyarus.dropwizard.guice.test.client.builder.track.RequestTracker} without real target.
 *
 * @author Vyacheslav Rusakov
 * @since 04.10.2025
 */
@SuppressWarnings({ "PMD.CouplingBetweenObjects", "PMD.ExcessivePublicCount", "PMD.TooManyMethods" })
public class BuilderMock implements Invocation.Builder {

    @Override
    public Invocation build(final String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation build(final String method, final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation buildGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation buildDelete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation buildPost(final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation buildPut(final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AsyncInvoker async() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder accept(final String... mediaTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder accept(final MediaType... mediaTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder acceptLanguage(final Locale... locales) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder acceptLanguage(final String... locales) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder acceptEncoding(final String... encodings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder cookie(final Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder cookie(final String name, final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder cacheControl(final CacheControl cacheControl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder header(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder headers(final MultivaluedMap<String, Object> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder property(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStageRxInvoker rx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends RxInvoker> T rx(final Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T get(final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T get(final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response put(final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T put(final Entity<?> entity, final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T put(final Entity<?> entity, final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response post(final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T post(final Entity<?> entity, final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T post(final Entity<?> entity, final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T delete(final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T delete(final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T options(final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T options(final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response trace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T trace(final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T trace(final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response method(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T method(final String name, final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T method(final String name, final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response method(final String name, final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T method(final String name, final Entity<?> entity, final Class<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T method(final String name, final Entity<?> entity, final GenericType<T> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
