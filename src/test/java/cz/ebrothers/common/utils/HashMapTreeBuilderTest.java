package cz.ebrothers.common.utils;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HashMapTreeBuilderTest {
    @Test
    void buildsNestedSectionsAndCanStartANewDocument() {
        HashMapTreeBuilder builder = new HashMapTreeBuilder();
        builder.addValue("root", 1);
        builder.openSection("section");
        builder.addValue("nested", 2);
        builder.closeSection();

        Map<String, Object> result = builder.build();
        assertEquals(1, result.get("root"));
        assertEquals(2, ((Map<?, ?>) result.get("section")).get("nested"));
        assertEquals(2, builder.getSectionValuesCount());

        builder.newDocument();
        assertEquals(0, builder.getSectionValuesCount());
    }
}
