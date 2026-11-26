package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComplexSpacialArrayTest {
    @Test
    void readsAndWritesComplexValuesAndDimensions() {
        ComplexSpacialArray array = new ComplexSpacialArray(
                new float[]{0, 1, 2, 3, 4, 5, 6, 7}, new float[8], 2, 2, 2);
        assertEquals(7, array.getRealValue(1, 1, 1));
        array.setRealValue(1, 0, 1, 10);
        array.setImagValue(1, 0, 1, -2);

        assertEquals(10, array.getRealValue(1, 0, 1));
        assertEquals(-2, array.getImagValue(1, 0, 1));
        assertArrayEquals(new int[]{2, 2, 2}, array.getDimensions());
        assertEquals(2, array.getDimensionX());
        assertEquals(2, array.getDimensionY());
        assertEquals(2, array.getDimensionZ());
    }
}
