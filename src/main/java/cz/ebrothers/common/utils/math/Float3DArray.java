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

    public Float3DArray(int xDim, int yDim, int zDim) {
        this.xDim = xDim;
        this.yDim = yDim;
        this.zDim = zDim;
        this.xyDim = xDim * yDim;
        this.data = new float[xyDim * zDim];
    }
    
    public Float3DArray(float[] inputData, int xDim, int yDim, int zDim) {
        this.data = inputData;
        this.xDim = xDim;
        this.yDim = yDim;
        this.zDim = zDim;
        this.xyDim = xDim * yDim;
    }
    
    public void set(int x, int y, int z, float value) {
        data[index(x, y, z)] = value;
    }

    public float get(int x, int y, int z) {
        return data[index(x, y, z)];
    }

    /**
     * NOTE: Compatible indexing with Matlab's MWNumericArray.getFloatData
     */
    private int index(int x, int y, int z) {
        return x + y * xDim + z * xyDim;
    }
    
    public float[] getData() {
        return data;
    }
    
    public int[] getDimensions() {
        return new int[] {xDim, yDim, zDim};
    }
    
    public int getDimensionX() {
        return xDim;
    }
    public int getDimensionY() {
        return yDim;
    }
    public int getDimensionZ() {
        return zDim;
    }
}
