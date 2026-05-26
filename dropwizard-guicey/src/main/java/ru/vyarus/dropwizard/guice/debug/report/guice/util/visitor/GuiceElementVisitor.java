package ru.vyarus.dropwizard.guice.debug.report.guice.util.visitor;

import com.google.inject.Binding;
import com.google.inject.spi.*;
import ru.vyarus.dropwizard.guice.debug.report.guice.model.BindingDeclaration;
import ru.vyarus.dropwizard.guice.debug.report.guice.model.DeclarationType;
import java.util.Collections;

/**
 * Guice SPI model elements visitor.
 *
 * @author Vyacheslav Rusakov
 * @since 21.08.2019
 */
@SuppressWarnings("checkstyle:ClassFanOutComplexity")
public class GuiceElementVisitor extends DefaultElementVisitor<BindingDeclaration> {

    private static final GuiceBindingVisitor BINDING_VISITOR = new GuiceBindingVisitor();

    @Override
    public <T> BindingDeclaration visit(final Binding<T> binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final InterceptorBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ScopeBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final TypeConverterBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final PrivateElements elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final TypeListenerBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingDeclaration visit(final ProvisionListenerBinding binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected BindingDeclaration visitOther(final Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    // other not covered cases
    /*@Override
    public <T> BindingDeclaration visit(final ProviderLookup<T> lookup) {
        // not structure
        return null;
    }

    @Override
    public <T> BindingDeclaration visit(final MembersInjectorLookup<T> lookup) {
        // not structure
        return null;
    }

    @Override
    public BindingDeclaration visit(final Message message) {
        // not structure
        return null;
    }

    @Override
    public BindingDeclaration visit(final InjectionRequest<?> request) {
        // not structure
        return null;
    }

    @Override
    public BindingDeclaration visit(final StaticInjectionRequest request) {
        // not structure
        return null;
    }

    @Override
    public BindingDeclaration visit(final RequireAtInjectOnConstructorsOption option) {
        // ignore options
        return null;
    }

    @Override
    public BindingDeclaration visit(final ModuleAnnotatedMethodScannerBinding binding) {
        // ignore options
        return null;
    }

    @Override
    public BindingDeclaration visit(final RequireExplicitBindingsOption option) {
        // ignore options
        return null;
    }

    @Override
    public BindingDeclaration visit(final DisableCircularProxiesOption option) {
        // ignore options
        return null;
    }

    @Override
    public BindingDeclaration visit(final RequireExactBindingAnnotationsOption option) {
        // ignore options
        return null;
    }*/
}
