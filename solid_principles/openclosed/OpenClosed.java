package solid_principles.openclosed;

public class OpenClosed implements Shape {
    int base, height;
    public OpenClosed(int base, int height){
        this.base = base;
        this.height = height;
    }
    public OpenClosed() {
        this.base = 0;
        this.height = 0;
    }

   @Override
    public double area() {
        return 0.5 * base * height;
    }
     static void main(String[] args){
        // Shape interface is created and it cannot be modified but can be extended -> Open for Extension and closed for modification
        Circle circle = new Circle(10);
        Rectangle rectangle = new Rectangle(5, 10);
       // OpenClosed triangle = new OpenClosed(10, 5);
        System.out.println(circle.area());
        System.out.println(rectangle.area());
        //System.out.println(triangle.area());
    }
}
