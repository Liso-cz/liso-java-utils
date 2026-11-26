package cz.ebrothers.common.utils.math;

/**
 * User: Jan Fryblík
 * Date: 18.09.2019
 * Time: 22:32
 */
public final class ComplexSpacialArray {

    private final Float3DArray real;
    private final Float3DArray imag;

    public ComplexSpacialArray(float[] real, float[] imag, int xDim, int yDim, int zDim) {
        assert(real.length == imag.length);
        
        this.real = new Float3DArray(real, xDim, yDim, zDim);
        this.imag = new Float3DArray(imag, xDim, yDim, zDim);
    }

    public float getRealValue(int x, int y, int z) {
        return real.get(x, y, z);
    }
    public float getImagValue(int x, int y, int z) {
        return imag.get(x, y, z);
    }
    
    public void setRealValue(int x, int y, int z, float value) {
        real.set(x, y, z, value);
    }
    public void setImagValue(int x, int y, int z, float value) {
        imag.set(x, y, z, value);
    }
    
    public float[] getRealArray() {
        return real.getData();
    }
    public float[] getImagArray() {
        return imag.getData();
    }
    
    public int[] getDimensions() {
        return real.getDimensions();
    }
    
    public int getDimensionX() {
        return real.getDimensionX();
    }
    public int getDimensionY() {
        return real.getDimensionY();
    }
    public int getDimensionZ() {
        return real.getDimensionZ();
    }
}
