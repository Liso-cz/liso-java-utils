package cz.ebrothers.common.utils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;

/**
 * Utility for easy and quick building of hashmap trees. Key always as {@code String}, value is {@code Object}.
 *
 * User: Jan Fryblík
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

    public HashMapTreeBuilder() {
        this.result = new LinkedHashMap<>();
        this.sectionStuck = new Stack<>();

        newDocument();
    }

    public void newDocument() {
        result.clear();
        sectionStuck.clear();

        cursor = result;
    }
    public Map<String, Object> build() {
        return result;
    }

    public int getSectionValuesCount() {
        return cursor.size();
    }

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
    public void closeSection() {
        final Map<String, Object> cursorParent = sectionStuck.pop();
        cursor = cursorParent;
    }

    public void addValue(String name, Object value) {
        cursor.put(name, value);
    }
}
