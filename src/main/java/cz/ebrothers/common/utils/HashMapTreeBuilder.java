package cz.ebrothers.common.utils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;

/**
 * Utility for easy and quick building of hashmap trees. Key always as {@code String}, value is {@code Object}.
 *
 * User: Liso_cz
 * Date: 04.06.2019
 * Time: 15:18
 */
public class HashMapTreeBuilder {

    /**
     * Complete result document, root of all.
     */
    private Map<String, Object> result;
    /**
     * Currently opened section.
     */
    private Map<String, Object> cursor;
    /**
     * All parents of currently opened section.
     */
    private Stack<Map<String, Object>> sectionStuck;

    /**
     * Creates a new builder and starts a new document.
     */
    public HashMapTreeBuilder() {
        this.result = new LinkedHashMap<>();
        this.sectionStuck = new Stack<>();

        newDocument();
    }

    /**
     * Starts a new document, clearing all previously built content.
     */
    public void newDocument() {
        result.clear();
        sectionStuck.clear();

        cursor = result;
    }

    /**
     * Builds and returns the complete result map.
     *
     * @return the result map
     */
    public Map<String, Object> build() {
        return result;
    }

    /**
     * Returns the number of values in the currently opened section.
     *
     * @return the section values count
     */
    public int getSectionValuesCount() {
        return cursor.size();
    }

    /**
     * Opens a section with the given name, making it the current cursor.
     *
     * @param name the name of the section to open
     */
    @SuppressWarnings("unchecked")
    public void openSection(String name) {
        Map<String, Object> sectionMap;
        if (cursor.containsKey(name)) {
            // section already exists
            sectionMap = (Map<String, Object>) cursor.get(name);
        } else {
            // add submap
            sectionMap = new HashMap<>();
            cursor.put(name, sectionMap);
        }

        // put it actual cursor on parent stack
        sectionStuck.push(cursor);

        // set new section as actual
        cursor = sectionMap;
    }

    /**
     * Closes the currently opened section, returning to its parent.
     */
    public void closeSection() {
        final Map<String, Object> cursorParent = sectionStuck.pop();
        cursor = cursorParent;
    }

    /**
     * Adds a value to the currently opened section.
     *
     * @param name  the name under which to store the value
     * @param value the value to store
     */
    public void addValue(String name, Object value) {
        cursor.put(name, value);
    }
}
