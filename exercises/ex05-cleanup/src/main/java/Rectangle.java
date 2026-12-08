/** A rectangle with a width and a height that can be scaled together. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width the initial width
   * @param height the initial height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Computes the area of this rectangle.
   *
   * @return the product of the width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiplies both dimensions by the given factor.
   *
   * @param factor the multiplier for each dimension
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the area of this rectangle with another rectangle's area.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle has the greater area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
