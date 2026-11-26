package cz.ebrothers.common.utils.pathresolver;

import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StrSubstitutorTest {
    @Test
    void recursivelySubstitutesKnownVariablesAndRemovesUnknownVariables() {
        Properties values = new Properties();
        values.setProperty("name", "Ada");
        values.setProperty("greeting", "Hello ${name}");
        StrSubstitutor substitutor = new StrSubstitutor(values);

        assertEquals("Hello Ada! ", substitutor.replace("${greeting}! ${missing}"));
        assertNull(substitutor.replace(null));
    }
}
