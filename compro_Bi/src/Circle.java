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