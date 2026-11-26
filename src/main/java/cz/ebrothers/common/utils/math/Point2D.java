package cz.ebrothers.common.utils.math;

/**
 * User: Jan Fryblík
 * Date: 12.11.2019
 * Time: 19:24
 */
public final class Point2D {

    private double x;
    private double y;

    public Point2D() {

    }
    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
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
}
