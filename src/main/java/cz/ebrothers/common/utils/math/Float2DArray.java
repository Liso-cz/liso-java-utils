package cz.ebrothers.common.utils.math;

/**
 * Memory efficient implementation of 2D array. 
 * @version 1.0.0 20.10.2020
 */
public class Float2DArray {

    private final int xDim;
    private final int yDim;
    private final float[] data;

    public Float2DArray(int xDim, int yDim) {
        this.xDim = xDim;
        this.yDim = yDim;
        this.data = new float[xDim * yDim];
    }
    
    public Float2DArray(float[] inputData, int xDim, int yDim) {
        this.data = inputData;
        this.xDim = xDim;
        this.yDim = yDim;
    }
    
    public void set(int x, int y, float value) {
        data[index(x, y)] = value;
    }

    public float get(int x, int y) {
        return data[index(x, y)];
    }
    
    private int index(int x, int y) {
        return x + y * xDim;
    }
    
    public float[] getData() {
        return data;
    }
    
    public int[] getDimensions() {
        return new int[] {xDim, yDim};
    }
    
    public int getDimensionX() {
        return xDim;
    }
    public int getDimensionY() {
        return yDim;
    }
}
