package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Float2DArrayTest {
    @Test
    void mapsCoordinatesToFlatDataAndExposesDimensions() {
        Float2DArray array = new Float2DArray(3, 2);
        array.set(2, 1, 4.5f);

        assertEquals(4.5f, array.get(2, 1));
        assertEquals(4.5f, array.getData()[5]);
        assertArrayEquals(new int[]{3, 2}, array.getDimensions());
        assertEquals(3, array.getDimensionX());
        assertEquals(2, array.getDimensionY());
    }
}
