package cz.ebrothers.common.utils.math;

/**
 * Memory efficient implementation of 3D array.
 * @version	1.0.0 20.10.2020
 */
public class Float3DArray {

    private final int xDim;
    private final int yDim;
    private final int zDim;
    private final int xyDim;
    private final float[] data;

    /**
     * Creates a new 3D array with the given dimensions, initialized to zeros.
     *
     * @param xDim the x dimension
     * @param yDim the y dimension
     * @param zDim the z dimension
     */
    public Float3DArray(int xDim, int yDim, int zDim) {
        this.xDim = xDim;
        this.yDim = yDim;
        this.zDim = zDim;
        this.xyDim = xDim * yDim;
        this.data = new float[xyDim * zDim];
    }

    /**
     * Creates a new 3D array wrapping the given input data.
     *
     * @param inputData the backing float array
     * @param xDim      the x dimension
     * @param yDim      the y dimension
     * @param zDim      the z dimension
     */
    public Float3DArray(float[] inputData, int xDim, int yDim, int zDim) {
        this.data = inputData;
        this.xDim = xDim;
        this.yDim = yDim;
        this.zDim = zDim;
        this.xyDim = xDim * yDim;
    }

    /**
     * Sets the value at the given coordinates.
     *
     * @param x     the x coordinate
     * @param y     the y coordinate
     * @param z     the z coordinate
     * @param value the value to set
     */
    public void set(int x, int y, int z, float value) {
        data[index(x, y, z)] = value;
    }

    /**
     * Returns the value at the given coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param z the z coordinate
     * @return the value at (x, y, z)
     */
    public float get(int x, int y, int z) {
        return data[index(x, y, z)];
    }

    /**
     * Computes the flat index for the given coordinates.
     * <p>
     * NOTE: Compatible indexing with Matlab's MWNumericArray.getFloatData
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param z the z coordinate
     * @return the flat index
     */
    private int index(int x, int y, int z) {
        return x + y * xDim + z * xyDim;
    }

    /**
     * Returns the backing float array.
     *
     * @return the backing array
     */
    public float[] getData() {
        return data;
    }

    /**
     * Returns the dimensions of the array as {@code [xDim, yDim, zDim]}.
     *
     * @return the dimensions
     */
    public int[] getDimensions() {
        return new int[] {xDim, yDim, zDim};
    }

    /**
     * Returns the x dimension.
     *
     * @return the x dimension
     */
    public int getDimensionX() {
        return xDim;
    }

    /**
     * Returns the y dimension.
     *
     * @return the y dimension
     */
    public int getDimensionY() {
        return yDim;
    }

    /**
     * Returns the z dimension.
     *
     * @return the z dimension
     */
    public int getDimensionZ() {
        return zDim;
    }
}
