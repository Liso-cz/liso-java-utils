package cz.ebrothers.common.utils.pathresolver;

import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class UriFactoryTest {
    @Test
    void normalizesPathsAndResolvesClasspathResources() throws Exception {
        UriFactory factory = new UriFactory(getClass().getClassLoader());

        URI webUri = factory.newURI("https://example.test/a\\b");
        assertEquals("/a/b", webUri.getPath());
        assertEquals("/tmp/a b", factory.newURI("file:/tmp/a b").getPath());
        assertEquals("file", factory.newURI("classpath:cz/ebrothers/common/utils/pathresolver/UriFactoryTest.class").getScheme());
        assertNull(factory.newURI("classpath:missing-resource"));
    }
}
