package ru.vyarus.dropwizard.guice.test.util.io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Stream duplicates all writes into two streams. Used to write all output into console together with
 * aggregation into separate stream (to be able to inspect output as string).
 *
 * @author Vyacheslav Rusakov
 * @since 20.11.2023
 */
public class EchoStream extends OutputStream {

    private final OutputStream out;

    private final OutputStream collector;

    /**
     * Create stream.
     *
     * @param out output streadm
     */
    public EchoStream(final OutputStream out) {
        this(out, new ByteArrayOutputStream());
    }

    /**
     * Create stream.
     *
     * @param out       output stream
     * @param collector "echo" stream
     */
    public EchoStream(final OutputStream out, final OutputStream collector) {
        this.out = out;
        this.collector = collector;
    }

    @Override
    public void write(final int i) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
