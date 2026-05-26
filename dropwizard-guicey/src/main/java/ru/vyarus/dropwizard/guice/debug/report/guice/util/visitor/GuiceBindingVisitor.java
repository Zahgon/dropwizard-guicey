package ru.vyarus.dropwizard.guice.debug.report.guice.util.visitor;

import com.google.inject.Key;
import com.google.inject.internal.UniqueAnnotations;
import com.google.inject.servlet.*;
import com.google.inject.spi.*;
import ru.vyarus.dropwizard.guice.debug.report.guice.model.BindingDeclaration;
import ru.vyarus.dropwizard.guice.debug.report.guice.model.DeclarationType;
import ru.vyarus.dropwizard.guice.debug.report.guice.util.GuiceModelUtils;
import java.util.Collections;

/**
 * Guice SPI model bindings visitor.
 * <p>
 * NOTE: Multibindings specific visitor is not implemented because it's useless.
 *
 * @author Vyacheslav Rusakov
 * @since 20.08.2019
 */
public class GuiceBindingVisitor implements ServletModuleTargetVisitor<Object, BindingDeclaration> {

    @Override
    public BindingDeclaration visit(final InstanceBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ProviderInstanceBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ProviderKeyBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final LinkedKeyBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ExposedBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final UntargettedBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ConstructorBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ConvertedConstantBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ProviderBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------------------------- Servlets
    @Override
    public BindingDeclaration visit(final LinkedFilterBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final InstanceFilterBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final LinkedServletBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final InstanceServletBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
