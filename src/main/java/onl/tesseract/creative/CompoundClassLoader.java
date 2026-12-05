package onl.tesseract.creative;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

public class CompoundClassLoader extends ClassLoader {

    private final Collection<? extends ClassLoader> loaders;

    public CompoundClassLoader(Collection<? extends ClassLoader> loaders, ClassLoader parent) {
        super(parent);
        this.loaders = loaders;
    }

    @Override
    public URL getResource(String name) {
        for (ClassLoader loader : loaders) {
            URL resource = loader.getResource(name);
            if (resource != null) {
                return resource;
            }
        }
        return null;
    }

    @Override
    public InputStream getResourceAsStream(String name) {
        for (ClassLoader loader : loaders) {
            InputStream stream = loader.getResourceAsStream(name);
            if (stream != null) {
                return stream;
            }
        }
        return null;
    }

    @Override
    public Enumeration<URL> getResources(String name) {
        List<URL> urls = new ArrayList<>();

        for (ClassLoader loader : this.loaders) {
            try {
                Enumeration<URL> resources = loader.getResources(name);

                while (resources.hasMoreElements()) {
                    URL resource = resources.nextElement();
                    if (resource != null && !urls.contains(resource)) {
                        urls.add(resource);
                    }
                }
            } catch (IOException ignored) {
            }
        }

        return Collections.enumeration(urls);
    }

    @Override
    public Class<?> loadClass(String name) throws ClassNotFoundException {
        for (ClassLoader loader : loaders) {
            try {
                return loader.loadClass(name);
            } catch (ClassNotFoundException ignored) {

            }
        }
        throw new ClassNotFoundException(name);
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        return this.loadClass(name);
    }
}
