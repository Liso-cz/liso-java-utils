package cz.ebrothers.common.utils.math;

/**
 * A complex 3D array, stored as separate real and imaginary Float3DArrays.
 *
 * User: Liso_cz
 * Date: 18.09.2019
 * Time: 22:32
 */
public final class ComplexSpacialArray {

    private final Float3DArray real;
    private final Float3DArray imag;

    /**
     * Creates a complex spatial array from the given real and imaginary data.
     *
     * @param real   the real data array
     * @param imag   the imaginary data array
     * @param xDim   the x dimension
     * @param yDim   the y dimension
     * @param zDim   the z dimension
     */
    public ComplexSpacialArray(float[] real, float[] imag, int xDim, int yDim, int zDim) {
        assert (real.length == imag.length);

        this.real = new Float3DArray(real, xDim, yDim, zDim);
        this.imag = new Float3DArray(imag, xDim, yDim, zDim);
    }

    /**
     * Returns the real value at the given coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param z the z coordinate
     * @return the real value
     */
    public float getRealValue(int x, int y, int z) {
        return real.get(x, y, z);
    }

    /**
     * Returns the imaginary value at the given coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param z the z coordinate
     * @return the imaginary value
     */
    public float getImagValue(int x, int y, int z) {
        return imag.get(x, y, z);
    }

    /**
     * Sets the real value at the given coordinates.
     *
     * @param x     the x coordinate
     * @param y     the y coordinate
     * @param z     the z coordinate
     * @param value the value to set
     */
    public void setRealValue(int x, int y, int z, float value) {
        real.set(x, y, z, value);
    }

    /**
     * Sets the imaginary value at the given coordinates.
     *
     * @param x     the x coordinate
     * @param y     the y coordinate
     * @param z     the z coordinate
     * @param value the value to set
     */
    public void setImagValue(int x, int y, int z, float value) {
        imag.set(x, y, z, value);
    }

    /**
     * Returns the real data array.
     *
     * @return the real array
     */
    public float[] getRealArray() {
        return real.getData();
    }

    /**
     * Returns the imaginary data array.
     *
     * @return the imaginary array
     */
    public float[] getImagArray() {
        return imag.getData();
    }

    /**
     * Returns the dimensions of the array as {@code [xDim, yDim, zDim]}.
     *
     * @return the dimensions
     */
    public int[] getDimensions() {
        return real.getDimensions();
    }

    /**
     * Returns the x dimension.
     *
     * @return the x dimension
     */
    public int getDimensionX() {
        return real.getDimensionX();
    }

    /**
     * Returns the y dimension.
     *
     * @return the y dimension
     */
    public int getDimensionY() {
        return real.getDimensionY();
    }

    /**
     * Returns the z dimension.
     *
     * @return the z dimension
     */
    public int getDimensionZ() {
        return real.getDimensionZ();
    }
}
