package ru.vyarus.dropwizard.guice.module.context.unique.item;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.dropwizard.core.Configuration;
import ru.vyarus.dropwizard.guice.module.support.DropwizardAwareModule;

/**
 * Base class for unique guice modules with access to dropwizard specific objects. Should be used
 * when {@link DropwizardAwareModule} should be unique, but it is impossible to also extend {@link UniqueModule}.
 * Read their javadocs for more details as current class combines abilities of both.
 *
 * @param <C> configuration type
 * @author Vyacheslav Rusakov
 * @since 13.12.2019
 */
@SuppressFBWarnings("EQ_COMPARING_CLASS_NAMES")
public abstract class UniqueDropwizardAwareModule<C extends Configuration> extends DropwizardAwareModule<C> {

    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
