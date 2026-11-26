package cz.ebrothers.common.utils.pathresolver;

import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VariablesExpanderTest {
    @Test
    void expandsConfiguredPropertiesAndUserHome() {
        Properties properties = new Properties();
        properties.setProperty("directory", "/var/app");
        properties.setProperty("nested", "${directory}/data");
        VariablesExpander expander = new VariablesExpander(properties);

        assertEquals("/var/app/data/file", expander.expand("${nested}/file"));
        assertEquals(System.getProperty("user.home") + "/file", expander.expand("~/file"));
    }
}
