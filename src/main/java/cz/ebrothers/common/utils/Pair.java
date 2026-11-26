package cz.ebrothers.common.utils;

/**
 * A simple generic pair holding two values.
 *
 * @param <U> the type of the first value
 * @param <V> the type of the second value
 */
public class Pair<U, V> {

    private U value1;
    private V value2;

    /**
     * Creates a new pair with the given values.
     *
     * @param value1 the first value
     * @param value2 the second value
     */
    public Pair(U value1, V value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    /**
     * Returns the first value.
     *
     * @return the first value
     */
    public U getValue1() {
        return value1;
    }

    /**
     * Returns the second value.
     *
     * @return the second value
     */
    public V getValue2() {
        return value2;
    }

    /**
     * Creates a new pair with the given values.
     *
     * @param value1 the first value
     * @param value2 the second value
     * @param <U>    the type of the first value
     * @param <V>    the type of the second value
     * @return a new pair holding the given values
     */
    public static <U, V> Pair<U, V> get(U value1, V value2) {
        return new Pair<U, V>(value1, value2);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((value1 == null) ? 0 : value1.hashCode());
        result = prime * result + ((value2 == null) ? 0 : value2.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Pair<?, ?> other = (Pair<?, ?>) obj;
        if (value1 == null) {
            if (other.value1 != null)
                return false;
        } else if (!value1.equals(other.value1))
            return false;
        if (value2 == null) {
            if (other.value2 != null)
                return false;
        } else if (!value2.equals(other.value2))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Pair: " + value1 + "," + value2;
    }
}
