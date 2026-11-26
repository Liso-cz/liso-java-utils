package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Float3DArrayTest {
    @Test
    void mapsThreeDimensionalCoordinatesToFlatData() {
        Float3DArray array = new Float3DArray(2, 2, 2);
        array.set(1, 0, 1, 8.5f);

        assertEquals(8.5f, array.get(1, 0, 1));
        assertEquals(8.5f, array.getData()[5]);
        assertArrayEquals(new int[]{2, 2, 2}, array.getDimensions());
        assertEquals(2, array.getDimensionX());
        assertEquals(2, array.getDimensionY());
        assertEquals(2, array.getDimensionZ());
    }
}
