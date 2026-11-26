package cz.ebrothers.common.utils.math;

/**
 * A point in 3D space with double precision coordinates.
 *
 * User: Liso_cz
 * Date: 12.11.2019
 * Time: 19:24
 */
public final class Point3D {

    private double x;
    private double y;
    private double z;

    /**
     * Creates a new point at the origin (0, 0, 0).
     */
    public Point3D() {

    }

    /**
     * Creates a new point with the given coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     * @param z the z coordinate
     */
    public Point3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     * Creates a new point as a copy of the given point.
     *
     * @param copy the point to copy
     */
    public Point3D(Point3D copy) {
        this.x = copy.getX();
        this.y = copy.getY();
        this.z = copy.getZ();
    }

    /**
     * Returns the x coordinate.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the x coordinate.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Returns the y coordinate.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the y coordinate.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Returns the z coordinate.
     *
     * @return the z coordinate
     */
    public double getZ() {
        return z;
    }

    /**
     * Sets the z coordinate.
     *
     * @param z the new z coordinate
     */
    public void setZ(double z) {
        this.z = z;
    }
}
