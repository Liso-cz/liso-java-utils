package cz.ebrothers.common.utils.math;

/**
 * A point in 2D space with double precision coordinates.
 *
 * User: Liso_cz
 * Date: 12.11.2019
 * Time: 19:24
 */
public final class Point2D {

    private double x;
    private double y;

    /**
     * Creates a new point at the origin (0, 0).
     */
    public Point2D() {

    }

    /**
     * Creates a new point with the given coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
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
}
