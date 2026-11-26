package cz.ebrothers.common.utils;

/**
 * User: Jan Fryblík Date: 23.11.2021 Time: 21:43
 */
public final class ArrayUtils {


    private ArrayUtils() {

    }

    public static double[] toDoubleArray(float[] floatArray) {
        double[] result = new double[floatArray.length];

        for (int i = 0; i < floatArray.length; i++) {
            float value = floatArray[i];
            result[i] = value;
        }

        return result;
    }

}
