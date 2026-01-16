class Circle {
    private double r;
    private double p = 3.14;

    public Circle(double r) {
        this.r = r;
    }

    public double getR() {
        return r;
    }
    public void setP(double p) {
        this.p = p;
    }
    public double getArea() {
        return 2*p*r;
    }
    public double getPerimeter() {
        return p*(r*r);
    }
    public double getDiameter() {
        return 2*r;
    }
}
public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(15);

        circle.setP(3.14);

        System.out.println("The area of the circle is " + circle.getArea());
        System.out.println("The perimeter of the circle is " + circle.getPerimeter());
        System.out.println("The diameter of the circle is " + circle.getDiameter());

    }
}
