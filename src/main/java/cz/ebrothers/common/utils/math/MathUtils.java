package cz.ebrothers.common.utils.math;

import com.google.common.math.DoubleMath;

import java.util.Arrays;

/**
 * User: Liso_cz
 * Date: 30.04.2020
 * Time: 20:59
 */
public final class MathUtils {

    private MathUtils() {

    }

    /**
     * Returns the maximum of the given values.
     *
     * @param values the values to compare
     * @return the maximum value
     */
    public static double max(double... values) {
        final double result = Arrays.stream(values).max().getAsDouble();
        return result;
    }

    /**
     * Returns the minimum of the given values.
     *
     * @param values the values to compare
     * @return the minimum value
     */
    public static double min(double... values) {
        final double result = Arrays.stream(values).min().getAsDouble();
        return result;
    }

    /**
     * Keeps value in interval [minValue ; maxValue]
     *
     * @param minValue the minimum allowed value
     * @param maxValue the maximum allowed value
     * @param value    the value to clamp
     * @return the clamped value
     */
    public static double keepInBounds(double minValue, double maxValue, double value) {
        double result = min(maxValue, max(minValue, value));
        return result;
    }

    /**
     * @param precision number of decimal digits
     * @param a         the first value
     * @param b         the second value
     *
     * @deprecated replace with Guice {@link com.google.common.math.DoubleMath#fuzzyEquals(double, double, double)}
     * @return {@code true} if the values are equal within the given precision
     */
    @Deprecated
    public static boolean areEqualDouble(double a, double b, int precision) {
        return Math.abs(a - b) <= Math.pow(10, -precision);
    }

    /**
     * Checks whether two values are equal within the given tolerance using Guava's fuzzy comparison.
     *
     * @param a        the first value
     * @param b        the second value
     * @param tolerance the allowed tolerance
     * @return {@code true} if the values are equal within the tolerance
     */
    public static boolean areEqual(double a, double b, double tolerance) {
        return DoubleMath.fuzzyEquals(a, b, tolerance);
    }

    /**
     * Checks whether two arrays are equal element-wise within the given tolerance.
     *
     * @param a        the first array
     * @param b        the second array
     * @param tolerance the allowed tolerance
     * @return {@code true} if both arrays have the same length and all elements are equal within tolerance
     */
    public static boolean areEqual(double[] a, double[] b, double tolerance) {
        if (a == null || b == null) {
            return false;
        }
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (!DoubleMath.fuzzyEquals(a[i], b[i], tolerance)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Returns the value from the given array that is closest to the given value.
     *
     * @param value the reference value
     * @param values the candidate values
     * @return the closest value
     */
    public static double getClosestValue(double value, double[] values) {
        int index = 0;
        double minDif = Double.MAX_VALUE;
        for (int i = 0; i < values.length; i++) {
            double dif = Math.abs(values[i] - value);
            if (dif < minDif) {
                minDif = dif;
                index = i;
            }
        }
        return values[index];
    }
}
