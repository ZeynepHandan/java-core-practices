public class Rectangle {
    private double length = 1;
    private double width = 1;

    Rectangle() {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public void setLength(int length) {
        if (length > 0 && length < 20.0) {
            this.length = length;
        }
    }

    public void setWidth(int width) {
        if (width > 0 && width < 20.0) {
            this.width = width;
        }
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return (2 * length) + (2 * width);
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimeter());
    }
}
