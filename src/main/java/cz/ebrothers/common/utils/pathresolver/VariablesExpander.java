package cz.ebrothers.common.utils.pathresolver;

import java.io.Serializable;
import java.util.Properties;
import java.util.regex.Matcher;

/**
 * This class is used to expand variables in the format <tt>${variable}</tt>$, using values from
 * {@link System#getenv()}, {@link System#getProperties()} and the <tt>Properties</tt> object specified in the
 * constructor (in inverse order; first match is accepted).
 *
 * @author Luigi R. Viggiano
 */
class VariablesExpander implements Serializable {

    private final StrSubstitutor substitutor;

    public VariablesExpander() {
        this(new Properties());
    }
    public VariablesExpander(Properties props) {
        Properties variables = new Properties();
        variables.putAll(System.getenv());
        variables.putAll(System.getProperties());
        variables.putAll(props);
        substitutor = new StrSubstitutor(variables);
    }

    public String expand(String path) {
        String expanded = expandUserHome(path);
        return substitutor.replace(expanded);
    }

    private String expandUserHome(String text) {
        if (text.equals("~"))
            return System.getProperty("user.home");
        if (text.indexOf("~/") == 0 || text.indexOf("file:~/") == 0 || text.indexOf("jar:file:~/") == 0)
            return text.replaceFirst("~/", Matcher.quoteReplacement(System.getProperty("user.home")) + "/");
        if (text.indexOf("~\\") == 0 || text.indexOf("file:~\\") == 0 || text.indexOf("jar:file:~\\") == 0)
            return text.replaceFirst("~\\\\", Matcher.quoteReplacement(System.getProperty("user.home")) + "\\\\");
        return text;
    }
}
