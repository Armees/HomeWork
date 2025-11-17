package old;

public class Triangle {
    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getArea() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public double getPerimeter() {
        return a + b + c;
    }

    public void modify(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void scale(double d) {
        this.a *= d;
        this.b *= d;
        this.c *= d;
    }

    @Override
    public String toString() {
        return "old.Triangle{" + a + "," + b + "," + c + "}";
    }

    public Triangle getAHalf() {
        double s=getArea();
        return new Triangle(a, (s/a)*2, Math.sqrt(a*a+(s/a*2)*(s/a*2)));
    }

    public boolean isEquilateral() {
        return a==b && b==c;
    }

    public boolean isIsosceles() {
        return a==b || b==c || a==c;
    }

    public boolean isRecangular() {
        return a*a+b*b==c*c || a*a+c*c==b*b || b*b+c*c==a*a;
    }
}
