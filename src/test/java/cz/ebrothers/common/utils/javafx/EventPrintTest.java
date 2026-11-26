package cz.ebrothers.common.utils.javafx;

import javafx.scene.Group;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class EventPrintTest {
    @Test
    void bindsDebugEventsToNode() {
        Group node = new Group();
        assertDoesNotThrow(() -> EventPrint.bindAllEvents(node));
    }
}
