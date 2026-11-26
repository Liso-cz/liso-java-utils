package cz.ebrothers.common.utils.math;

import com.google.common.math.DoubleMath;

import java.util.Arrays;

/**
 * User: Jan Fryblík
 * Date: 30.04.2020
 * Time: 20:59
 */
public final class MathUtils {

    private MathUtils() {

    }

    public static double max(double... values) {
        final double result = Arrays.stream(values).max().getAsDouble();
        return result;
    }
    public static double min(double... values) {
        final double result = Arrays.stream(values).min().getAsDouble();
        return result;
    }

    /**
     * Keeps value in interval [minValue ; maxValue]
     *
     * @param minValue
     * @param maxValue
     * @param value
     * @return
     */
    public static double keepInBounds(double minValue, double maxValue, double value) {
        double result = min(maxValue, max(minValue, value));
        return result;
    }

    /**
     *@param precision number of decimal digits
     *
     * @deprecated replace with Guice {@link com.google.common.math.DoubleMath#fuzzyEquals(double, double, double)}
     */
    public static boolean areEqualDouble(double a, double b, int precision) {
        return Math.abs(a - b) <= Math.pow(10, -precision);
    }

    public static boolean areEqual(double a, double b, double tolerance) {
        return DoubleMath.fuzzyEquals(a, b, tolerance);
    }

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
