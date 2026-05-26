package ru.vyarus.dropwizard.guice.module.installer.scanner.util;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Modifier;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * Reflection utility taken from orientdb (http://orientechnologies.com).
 * Helper class to browse .class files.
 *
 * @author Antony Stubbs
 */
@SuppressWarnings("all")
public final class OReflectionHelper {

    private static final String CLASS_EXTENSION = ".class";

    private OReflectionHelper() {
    }

    /**
     * Preserved for backwards compatibility.
     *
     * @param iPackageName package
     * @param iClassLoader class loader
     * @return classes in package
     * @throws ClassNotFoundException on error
     */
    public static List<Class<?>> getClassesFor(final String iPackageName, final ClassLoader iClassLoader) throws ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for classes in package.
     *
     * @param iPackageName           package
     * @param iClassLoader           class loader
     * @param acceptProtectedClasses true to accept protected classes
     * @return classes in package
     * @throws ClassNotFoundException on error
     */
    @SuppressFBWarnings("DCN_NULLPOINTER_EXCEPTION")
    public static List<Class<?>> getClassesFor(final String iPackageName, final ClassLoader iClassLoader, final boolean acceptProtectedClasses) throws ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recursive method used to find all classes in a given directory and subdirs.
     *
     * @param iDirectory   The base directory
     * @param iPackageName The package name for classes found inside the base directory
     * @return The classes
     * @throws ClassNotFoundException
     */
    private static List<Class<?>> findClasses(final File iDirectory, String iPackageName, ClassLoader iClassLoader, boolean acceptProtected) throws ClassNotFoundException {
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        if (!iDirectory.exists()) {
            return classes;
        }
        iPackageName += "." + iDirectory.getName();
        String className;
        final File[] files = iDirectory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    if (file.getName().contains(".")) {
                        continue;
                    }
                    classes.addAll(findClasses(file, iPackageName, iClassLoader, acceptProtected));
                } else if (file.getName().endsWith(CLASS_EXTENSION)) {
                    className = file.getName().substring(0, file.getName().length() - CLASS_EXTENSION.length());
                    final Class<?> cls = Class.forName(iPackageName + '.' + className, true, iClassLoader);
                    if (isAcceptibleClass(cls, acceptProtected)) {
                        classes.add(cls);
                    }
                }
            }
        }
        return classes;
    }

    private static boolean isAcceptibleClass(final Class type, final boolean acceptProtected) {
        // only public non-anonymous classes allowed
        return Modifier.isPublic(type.getModifiers()) || (acceptProtected && // package private or protected
        (type.getModifiers() == 0 || Modifier.isProtected(type.getModifiers())));
    }
}
