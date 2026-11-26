package cz.ebrothers.common.utils.pathresolver;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/**
 * User: Liso_cz
 * Date: 15.11.2018
 * Time: 0:48
 */
public class UriFactory {
    private static final String CLASSPATH_PROTOCOL = "classpath:";
    private static final String FILE_PROTOCOL = "file:";

    private final transient ClassLoader classLoader;
    private final VariablesExpander expander;

    /**
     * Creates a new {@link UriFactory} with the given class loader and a default {@link VariablesExpander}.
     *
     * @param classLoader the class loader used to resolve classpath resources
     */
    public UriFactory(ClassLoader classLoader) {
        this(classLoader, new VariablesExpander());
    }

    /**
     * Creates a new {@link UriFactory} with the given class loader and variable expander.
     *
     * @param classLoader the class loader used to resolve classpath resources
     * @param expander    the variable expander used to expand URI specs
     */
    public UriFactory(ClassLoader classLoader, VariablesExpander expander) {
        this.classLoader = classLoader;
        this.expander = expander;
    }

    /**
     * Creates a new URI from the given specification, expanding variables and fixing path separators.
     *
     * @param spec the URI specification
     * @return the created URI, or {@code null} if a classpath resource is not found
     * @throws URISyntaxException if the specification cannot be parsed as a URI
     */
    public URI newURI(String spec) throws URISyntaxException {
        String expanded = expand(spec);
        String fixed = fixBackslashesToSlashes(expanded);
        if (fixed.startsWith(CLASSPATH_PROTOCOL)) {
            String path = fixed.substring(CLASSPATH_PROTOCOL.length());
            URL url = classLoader.getResource(path);
            if (url == null)
                return null;
            return url.toURI();
        } else if (fixed.startsWith(FILE_PROTOCOL)) {
            String path = fixSpacesToPercentTwenty(fixed);
            return new URI(path);
        } else {
            return new URI(fixed);
        }
    }

    private String expand(String path) {
        return expander.expand(path);
    }

    private String toClasspathURLSpec(String name) {
        return CLASSPATH_PROTOCOL + name.replace('.', '/');
    }

    private String fixBackslashesToSlashes(String path) {
        return path.replace('\\', '/');
    }

    private String fixSpacesToPercentTwenty(String path) {
        return path.replace(" ", "%20");
    }
}
