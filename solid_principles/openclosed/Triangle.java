package solid_principles.openclosed;

public class Triangle implements Shape {
    int base, height;
    Triangle(int base, int height){
        this.base = base;
        this.height = height;
    }
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}
