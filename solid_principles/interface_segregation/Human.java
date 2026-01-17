package solid_principles.interface_segregation;

public class Human implements Eatable, Workable{
    String name;
    public Human(String name){
        this.name = name;
    }

    @Override
    public void canEat() {
        System.out.println(name+" is eating");
    }

    @Override
    public void canWork() {
        System.out.println(name+" is working");
    }
}
