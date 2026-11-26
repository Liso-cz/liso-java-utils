package cz.ebrothers.common.utils.math;

import static java.lang.Math.PI;

/**
 * Matrix of complex numbers, stored as separate real and imaginary float arrays.
 *
 * User: Liso_cz
 * Date: 18.09.2019
 * Time: 22:49
 */
public final class ComplexMatrix {

    private float[][] real;
    private float[][] imag;

    /**
     * Creates an empty complex matrix.
     */
    public ComplexMatrix() {

    }

    /**
     * Creates a complex matrix with the given dimensions.
     *
     * @param dimensions the dimensions as {@code [width, length]}
     */
    public ComplexMatrix(int[] dimensions) {
        this.real = new float[dimensions[0]][dimensions[1]];
        this.imag = new float[dimensions[0]][dimensions[1]];
    }

    /**
     * Creates a complex matrix with the given width and length.
     *
     * @param width  the width
     * @param length the length
     */
    public ComplexMatrix(int width, int length) {
        this.real = new float[width][length];
        this.imag = new float[width][length];
    }

    /**
     * Creates a complex matrix from the given real and imaginary parts.
     *
     * @param real the real part
     * @param imag the imaginary part
     */
    public ComplexMatrix(float[][] real, float[][] imag) {
        this.real = real;
        this.imag = imag;
    }

    /**
     * Returns the real part of the matrix.
     *
     * @return the real part
     */
    public float[][] getReal() {
        return real;
    }

    /**
     * Sets the real part of the matrix.
     *
     * @param real the real part
     */
    public void setReal(float[][] real) {
        this.real = real;
    }

    /**
     * Returns the imaginary part of the matrix.
     *
     * @return the imaginary part
     */
    public float[][] getImag() {
        return imag;
    }

    /**
     * Sets the imaginary part of the matrix.
     *
     * @param imag the imaginary part
     */
    public void setImag(float[][] imag) {
        this.imag = imag;
    }
}
