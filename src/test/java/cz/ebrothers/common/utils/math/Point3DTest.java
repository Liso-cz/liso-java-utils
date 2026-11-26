package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Point3DTest {
    @Test
    void copiesAndUpdatesCoordinates() {
        Point3D original = new Point3D(1, 2, 3);
        Point3D copy = new Point3D(original);
        copy.setX(4);
        copy.setY(5);
        copy.setZ(6);

        assertEquals(1, original.getX());
        assertEquals(2, original.getY());
        assertEquals(3, original.getZ());
        assertEquals(4, copy.getX());
        assertEquals(5, copy.getY());
        assertEquals(6, copy.getZ());
    }
}
