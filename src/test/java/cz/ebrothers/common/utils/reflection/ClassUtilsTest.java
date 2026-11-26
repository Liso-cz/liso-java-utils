package cz.ebrothers.common.utils.reflection;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClassUtilsTest {
    @Test
    void checksAssignableClasses() {
        Object value = "text";
        assertTrue(ClassUtils.isAssignableFrom(value, new Class<?>[]{Integer.class, CharSequence.class}));
        assertFalse(ClassUtils.isAssignableFrom(value, new Class<?>[]{Integer.class, Number.class}));
    }
}
