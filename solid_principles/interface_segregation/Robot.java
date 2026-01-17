package solid_principles.interface_segregation;

public class Robot implements Workable{
    String robot;
    public Robot(String name){
        this.robot = name;
    }
    public void canWork(){
        System.out.println(robot+" is working.");
    }
}
