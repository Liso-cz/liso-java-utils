package cz.ebrothers.common.utils.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MathUtilsTest {
    @Test
    void calculatesRangesClampsAndComparesWithTolerance() {
        assertEquals(8, MathUtils.max(1, 8, 3));
        assertEquals(1, MathUtils.min(1, 8, 3));
        assertEquals(5, MathUtils.keepInBounds(0, 5, 9));
        assertTrue(MathUtils.areEqual(1.0, 1.01, 0.02));
        assertFalse(MathUtils.areEqual(new double[]{1, 2}, new double[]{1, 2.1}, 0.05));
        assertTrue(MathUtils.areEqual(new double[]{1, 2}, new double[]{1.01, 2.01}, 0.02));
        assertEquals(4, MathUtils.getClosestValue(3.6, new double[]{1, 4, 8}));
    }
}
