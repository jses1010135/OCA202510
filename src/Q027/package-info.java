package Q027;
//The class is poorly encapsulated.
// You need to change the circle class to compute and return the area instead.
// Which three modifications are necessary to ensure that the class is being properly encapsulated? (Choose 3)

    //public class Circle {
    //    double radius;
    //    public double area;
    //    public Circle (double r) { radius = r; }
    //    public double getRadius() { return radius; }
    //    public void setRadius (double r) { radius = r; }
    //    public double getArea () { return /* ??? */; }
    //}
    //
    //class App {
    //    public static void main(String[] args) {
    //        Circle c1 = new Circle(17.4);
    //        c1.area = Math.PI * c1.getRadius() * c1.getRadius();
    //    }
    //}

        //A. Remove the area field. (正確答案之一)
        // B. Change the getArea () method public double getArea () { return area; } (正確答案之一)
        // C. When the radius is set in the Circle constructor and the setRadius () method, recomputed the area and store it into the area field (正確答案之一)
        // D. Change the getRadius () method: public double getRadius () { area = Math.PI * radius * radius; return radius; }