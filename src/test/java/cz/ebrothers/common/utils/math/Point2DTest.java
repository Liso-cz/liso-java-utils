package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Point2DTest {
    @Test
    void initializesAndUpdatesCoordinates() {
        Point2D origin = new Point2D();
        assertEquals(0, origin.getX());
        assertEquals(0, origin.getY());

        Point2D point = new Point2D(1.5, -2);
        point.setX(3);
        point.setY(4);
        assertEquals(3, point.getX());
        assertEquals(4, point.getY());
    }
}
