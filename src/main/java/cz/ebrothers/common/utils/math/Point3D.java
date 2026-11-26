package cz.ebrothers.common.utils.math;

/**
 * User: Jan Fryblík
 * Date: 12.11.2019
 * Time: 19:24
 */
public final class Point3D {

    private double x;
    private double y;
    private double z;

    public Point3D() {

    }
    public Point3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public Point3D(Point3D copy) {
        this.x = copy.getX();
        this.y = copy.getY();
        this.z = copy.getZ();
    }

    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return z;
    }
    public void setZ(double z) {
        this.z = z;
    }
}
