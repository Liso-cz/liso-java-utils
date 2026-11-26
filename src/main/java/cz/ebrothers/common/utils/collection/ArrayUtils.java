package cz.ebrothers.common.utils.collection;

/**
 * Utility methods for working with arrays.
 * @version 1.0.0 23.11.2021
 */
public final class ArrayUtils {


	private ArrayUtils() {

	}

	/**
	 * Converts a float array into a double array.
	 *
	 * @param floatArray the source float array
	 * @return a new double array containing the same values
	 */
	public static double[] toDoubleArray(float[] floatArray) {
		double[] result = new double[floatArray.length];

		for (int i = 0; i < floatArray.length; i++) {
			float value = floatArray[i];
			result[i] = value;
		}

		return result;
	}

}
