package cz.ebrothers.common.utils.javafx;

import javafx.scene.shape.Rectangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class NodeAreaComparatorTest {
    @Test
    void comparesNodeAreasInBothDirections() {
        Rectangle small = new Rectangle(2, 3);
        Rectangle large = new Rectangle(4, 5);

        assertTrue(new NodeAreaComparator(false).compare(small, large) < 0);
        assertTrue(new NodeAreaComparator(true).compare(small, large) > 0);
    }
}
