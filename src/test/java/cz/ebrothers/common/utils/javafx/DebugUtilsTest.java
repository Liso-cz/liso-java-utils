package cz.ebrothers.common.utils.javafx;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DebugUtilsTest {
    @Test
    void printsCollectionItems() {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(output)) {
            System.setOut(capture);
            DebugUtils.printCollection(List.of("first", "second"));
        } finally {
            System.setOut(original);
        }

        String text = output.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Object at 0 position = first"));
        assertTrue(text.contains("Object at 1 position = second"));
    }
}
