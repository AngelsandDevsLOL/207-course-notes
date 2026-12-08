/**
 * Rectangle class docstring.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Rectangle constructor.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * area docstring.
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * isLargerThan docstring.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
