package cz.ebrothers.common.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Generates unique one-based IDs.
 *
 * Capable to hold several named generators.
 *
 * User: Jan Fryblik Date: 27.4.2015 Time: 16:08
 */
public final class IdGenerator {

	public static final long DEFAULT_START_ID = 0;

	private Map<String, Long> generators;

	public IdGenerator() {
		this.generators = new HashMap<>();
		this.generators.put(null, DEFAULT_START_ID); // general id generator

		resetAll();
	}

	/**
	 * Returns next value for general id counter. (general is with key {@code NULL})
	 * @return
	 */
	public long nextUniqueId() {
		return nextUniqueId(null);
	}
	/**
	 * Returns next value for given id counter. If counter doesnt exist then is created with
	 * start value {@code DEFAULT_START_ID}.
	 *
	 * @param counterId
	 * @return
	 */
	public long nextUniqueId(String counterId) {
		Long lastId = getValue(counterId);
		lastId++;

		setValue(counterId, lastId);

		return lastId;
	}
	public long popNextUniqueId(String counterId) {
		Long lastId = getValue(counterId);
		lastId++;

		return lastId;
	}
	public long currentUniqueId(String counterId) {
		Long lastId = getValue(counterId);
		return lastId;
	}

	/**
	 * Resets all counters to {@code DEFAULT_START_ID} value.
	 */
	public void resetAll() {
		for (String s : generators.keySet()) {
			setValue(s, DEFAULT_START_ID);
		}
	}

	/**
	 * Gets value of id counter without incrementing it.
	 *
	 * @param counterId
	 * @return
	 */
	private Long getValue(String counterId) {
		Long lastId = generators.get(counterId);
		if (lastId == null)
			lastId = DEFAULT_START_ID;

		return lastId;
	}
	/**
	 * Sets new value for id counter.
	 * @param id
	 * @param value
	 */
	private void setValue(String id, long value) {
		generators.put(id, value);
	}
}

