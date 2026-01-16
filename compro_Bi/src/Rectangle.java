public class Rectangle {
    private double r;
    private double p;

    public Rectangle(double r) {
        this.r = r;
    }

    public double getWidth() {
        return r;
    }
    public void setWidth(double p) {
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