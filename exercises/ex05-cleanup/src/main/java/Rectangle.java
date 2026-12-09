/**
 * Represents a rectangle with width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a Rectangle with the given width and height.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Computes the area of this rectangle.
     *
     * @return the area of the rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the multiplier applied to width and height
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Checks whether this rectangle has a larger area than another rectangle.
     *
     * @param other the other rectangle to compare against
     * @return true if this rectangle is larger than the other, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}