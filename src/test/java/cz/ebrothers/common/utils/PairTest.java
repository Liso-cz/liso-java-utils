package cz.ebrothers.common.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PairTest {
    @Test
    void exposesValuesAndImplementsValueEquality() {
        Pair<String, Integer> pair = Pair.get("item", 3);

        assertEquals("item", pair.getValue1());
        assertEquals(3, pair.getValue2());
        assertEquals(pair, new Pair<>("item", 3));
        assertEquals(pair.hashCode(), new Pair<>("item", 3).hashCode());
        assertNotEquals(pair, new Pair<>("item", 4));
    }
}
