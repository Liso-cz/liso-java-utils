package cz.ebrothers.common.utils.collection;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollectionUtilsTest {
    @Test
    void readsAndRemovesListItemsAndIndexes() {
        List<String> values = new ArrayList<>(Arrays.asList("a", "b", "c", "d"));
        assertEquals("a", CollectionUtils.getFirstItem(values));
        assertEquals("d", CollectionUtils.getLastItem(values));
        assertTrue(CollectionUtils.isFirstItem(values, "a"));
        assertTrue(CollectionUtils.isLastItem(values, "d"));
        assertEquals("c", CollectionUtils.getNext(values, 1));
        assertEquals("b", CollectionUtils.getPrevious(values, 2));
        assertTrue(CollectionUtils.isSideIndex(values, 3));

        CollectionUtils.removeAtIndexes(values, new ArrayList<>(Arrays.asList(1, 3)));
        assertEquals(List.of("a", "c"), values);
        CollectionUtils.removeLastItem(values);
        assertEquals(List.of("a"), values);
        assertNull(CollectionUtils.getFirstItem(List.of()));
        assertFalse(CollectionUtils.isFirstItem(List.of(), "a"));
    }
}
