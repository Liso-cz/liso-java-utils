package cz.ebrothers.common.utils.math;

/**
 * Memory efficient implementation of 2D array.
 * @version 1.0.0 20.10.2020
 */
public class Float2DArray {

    private final int xDim;
    private final int yDim;
    private final float[] data;

    /**
     * Creates a new 2D array with the given dimensions, initialized to zeros.
     *
     * @param xDim the number of columns
     * @param yDim the number of rows
     */
    public Float2DArray(int xDim, int yDim) {
        this.xDim = xDim;
        this.yDim = yDim;
        this.data = new float[xDim * yDim];
    }

    /**
     * Creates a new 2D array wrapping the given input data.
     *
     * @param inputData the backing float array
     * @param xDim      the number of columns
     * @param yDim      the number of rows
     */
    public Float2DArray(float[] inputData, int xDim, int yDim) {
        this.data = inputData;
        this.xDim = xDim;
        this.yDim = yDim;
    }

    /**
     * Sets the value at the given coordinates.
     *
     * @param x     the column index
     * @param y     the row index
     * @param value the value to set
     */
    public void set(int x, int y, float value) {
        data[index(x, y)] = value;
    }

    /**
     * Returns the value at the given coordinates.
     *
     * @param x the column index
     * @param y the row index
     * @return the value at (x, y)
     */
    public float get(int x, int y) {
        return data[index(x, y)];
    }

    private int index(int x, int y) {
        return x + y * xDim;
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
     * Returns the dimensions of the array as {@code [xDim, yDim]}.
     *
     * @return the dimensions
     */
    public int[] getDimensions() {
        return new int[] {xDim, yDim};
    }

    /**
     * Returns the number of columns.
     *
     * @return the x dimension
     */
    public int getDimensionX() {
        return xDim;
    }

    /**
     * Returns the number of rows.
     *
     * @return the y dimension
     */
    public int getDimensionY() {
        return yDim;
    }
}
