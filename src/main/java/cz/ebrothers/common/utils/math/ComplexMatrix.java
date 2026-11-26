package cz.ebrothers.common.utils.math;

import static java.lang.Math.PI;

/**
 * User: Jan Fryblík
 * Date: 18.09.2019
 * Time: 22:49
 */
public final class ComplexMatrix {

    private float[][] real;
    private float[][] imag;

    public ComplexMatrix() {

    }
    public ComplexMatrix(int[] dimensions) {
        this.real = new float[dimensions[0]][dimensions[1]];
        this.imag = new float[dimensions[0]][dimensions[1]];
    }
    public ComplexMatrix(int width, int length) {
        this.real = new float[width][length];
        this.imag = new float[width][length];
    }
    public ComplexMatrix(float[][] real, float[][] imag) {
        this.real = real;
        this.imag = imag;
    }

    public float[][] getReal() {
        return real;
    }
    public void setReal(float[][] real) {
        this.real = real;
    }

    public float[][] getImag() {
        return imag;
    }
    public void setImag(float[][] imag) {
        this.imag = imag;
    }
}
