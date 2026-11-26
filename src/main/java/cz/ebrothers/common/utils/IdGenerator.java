package cz.ebrothers.common.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Generates unique one-based IDs.
 * <p>
 * Capable to hold several named generators.
 * </p>
 *
 * User: Liso_cz Date: 27.4.2015 Time: 16:08
 */
public final class IdGenerator {

    /**
     * The default start value used for id counters.
     */
    public static final long DEFAULT_START_ID = 0;

    private Map<String, Long> generators;

    /**
     * Creates a new id generator with a general counter (key {@code null}) initialized to {@link #DEFAULT_START_ID}.
     */
    public IdGenerator() {
        this.generators = new HashMap<>();
        this.generators.put(null, DEFAULT_START_ID); // general id generator

        resetAll();
    }

    /**
     * Returns next value for the general id counter. (general is with key {@code null})
     *
     * @return the next unique id
     */
    public long nextUniqueId() {
        return nextUniqueId(null);
    }

    /**
     * Returns next value for the given id counter. If the counter does not exist then it is created with
     * start value {@link #DEFAULT_START_ID}.
     *
     * @param counterId the id of the counter
     * @return the next unique id for the counter
     */
    public long nextUniqueId(String counterId) {
        Long lastId = getValue(counterId);
        lastId++;

        setValue(counterId, lastId);

        return lastId;
    }

    /**
     * Returns the next value for the given id counter without storing it (the counter is not incremented persistently).
     *
     * @param counterId the id of the counter
     * @return the next unique id for the counter
     */
    public long popNextUniqueId(String counterId) {
        Long lastId = getValue(counterId);
        lastId++;

        return lastId;
    }

    /**
     * Returns the current value of the given id counter.
     *
     * @param counterId the id of the counter
     * @return the current id value
     */
    public long currentUniqueId(String counterId) {
        Long lastId = getValue(counterId);
        return lastId;
    }

    /**
     * Resets all counters to {@link #DEFAULT_START_ID} value.
     */
    public void resetAll() {
        for (String s : generators.keySet()) {
            setValue(s, DEFAULT_START_ID);
        }
    }

    /**
     * Gets value of id counter without incrementing it.
     *
     * @param counterId the id of the counter
     * @return the counter value, or {@link #DEFAULT_START_ID} if the counter does not exist
     */
    private Long getValue(String counterId) {
        Long lastId = generators.get(counterId);
        if (lastId == null)
            lastId = DEFAULT_START_ID;

        return lastId;
    }

    /**
     * Sets new value for id counter.
     *
     * @param id    the id of the counter
     * @param value the new value
     */
    private void setValue(String id, long value) {
        generators.put(id, value);
    }
}
