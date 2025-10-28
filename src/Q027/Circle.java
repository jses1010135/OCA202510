package Q027;

public class Circle {
    double radius;
    //public double area;A
    public Circle (double r) { radius = r; }
    public double getRadius() { return radius; }
    public void setRadius (double r) { radius = r; }
    public double getArea () { return Math.PI * radius * radius; }//B
}


