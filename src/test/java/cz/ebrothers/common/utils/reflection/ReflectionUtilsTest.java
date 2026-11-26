package cz.ebrothers.common.utils.reflection;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReflectionUtilsTest {
    public interface Holder<T> { }

    public static class StringHolder implements Holder<String> { }

    public static class Bean {
        private String name = "Ada";

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String greet(String subject) { return "Hello " + subject; }
    }

    @Test
    void findsFieldsMethodsPropertiesAndGenericTypes() throws Exception {
        Bean bean = new Bean();
        Field field = ReflectionUtils.getField(bean, "name");
        assertNotNull(field);
        assertEquals("Ada", field.get(bean));
        assertTrue(ReflectionUtils.isField(Bean.class, "name"));
        assertNull(ReflectionUtils.findField(Bean.class, "missing"));
        assertEquals("Hello Ada", ReflectionUtils.invoke(bean, "greet", "Ada"));
        assertEquals(String.class, ReflectionUtils.getGenericType(new StringHolder(), Holder.class));
        assertNotNull(ReflectionUtils.findGetterMethod(Bean.class, field));
        assertNotNull(ReflectionUtils.findSetterMethod(Bean.class, field));
        assertTrue(ReflectionUtils.hasDefaultConstructor(Bean.class));
    }
}
