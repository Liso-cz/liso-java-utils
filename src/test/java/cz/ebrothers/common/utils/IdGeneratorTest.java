package cz.ebrothers.common.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IdGeneratorTest {
    @Test
    void keepsIndependentCountersAndSupportsPeekAndReset() {
        IdGenerator generator = new IdGenerator();
        assertEquals(1, generator.nextUniqueId());
        assertEquals(1, generator.nextUniqueId("named"));
        assertEquals(2, generator.popNextUniqueId("named"));
        assertEquals(1, generator.currentUniqueId("named"));

        generator.resetAll();
        assertEquals(1, generator.nextUniqueId("named"));
        assertEquals(1, generator.nextUniqueId());
    }
}
