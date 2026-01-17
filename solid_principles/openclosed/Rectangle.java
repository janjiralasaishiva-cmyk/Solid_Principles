package solid_principles.openclosed;

public class Rectangle implements Shape {
    int length, breadth;
    public Rectangle(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double area() {
        return length * breadth;
    }
}
