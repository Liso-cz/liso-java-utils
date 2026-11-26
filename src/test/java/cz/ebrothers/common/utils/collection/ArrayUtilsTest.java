package cz.ebrothers.common.utils.collection;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ArrayUtilsTest {
    @Test
    void convertsFloatValuesToDoubles() {
        assertArrayEquals(new double[]{1.5, -2.0}, ArrayUtils.toDoubleArray(new float[]{1.5f, -2.0f}));
    }
}
