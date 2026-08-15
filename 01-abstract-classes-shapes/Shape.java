import java.util.Scanner;

abstract public class Shape {
    abstract public double area();

    abstract public double perimeter();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Yarıçapı giriniz:");
        double r = input.nextDouble();
        Circle circle = new Circle(r);
        System.out.println(circle.area());
        System.out.println(circle.perimeter());

        System.out.println("Uzun kenarı ve kısa kenarı giriniz:");
        double ls = input.nextDouble();
        double ss = input.nextDouble();
        Rectangle rectangle = new Rectangle(ls, ss);
        System.out.println(rectangle.area());
        System.out.println(rectangle.perimeter());

        System.out.println("Kenar değerini giriniz:");
        double e = input.nextDouble();
        Square square = new Square(e);
        System.out.println(square.area());
        System.out.println(square.perimeter());

        input.close();
    }
}

class Circle extends Shape {// javada abstarct class da interface de implemente etme
                            // işlemi yapar ama koda dökerken abstract da extends kullanırız
                            // interface lerde implements i
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double area() {// abstract class ın abstract metodunu override etmek zorundayız
                          // çünkü her şeklin farklı alanı ve çevresi vardır
        return Math.PI * radius * radius;
    }

    public double perimeter() {// abstract class ın abstract metodunu override etmek zorundayız
                               // çünkü her şeklin farklı alanı ve çevresi vardır
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private double longSide;
    private double shortSide;

    public Rectangle(double longSide, double shortSide) {
        this.longSide = longSide;
        this.shortSide = shortSide;
    }

    public double getLongSide() {
        return longSide;
    }

    public double getShortSide() {
        return shortSide;
    }

    public void setLongSide(double longSide) {
        this.longSide = longSide;
    }

    public void setShortSide(double shortSide) {
        this.shortSide = shortSide;
    }

    public double area() {// abstract class ın abstract metodunu override etmek zorundayız
                          // çünkü her şeklin farklı alanı ve çevresi vardır
        return longSide * shortSide;
    }

    public double perimeter() {// abstract class ın abstract metodunu override etmek zorundayız
        // çünkü her şeklin farklı alanı ve çevresi vardır
        return (2 * longSide) + (2 * shortSide);
    }
}

class Square extends Shape {
    private double edge;

    public Square(double edge) {
        this.edge = edge;
    }

    public double getEdge() {
        return edge;
    }

    public void setEdge(double edge) {
        this.edge = edge;
    }

    public double area() {// abstract class ın abstract metodunu override etmek zorundayız
                          // çünkü her şeklin farklı alanı ve çevresi vardır
        return edge * edge;
    }

    public double perimeter() {// abstract class ın abstract metodunu override etmek zorundayız
        // çünkü her şeklin farklı alanı ve çevresi vardır
        return 4 * edge;
    }
}
