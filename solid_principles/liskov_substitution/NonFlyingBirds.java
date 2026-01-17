package solid_principles.liskov_substitution;

public class NonFlyingBirds implements Bird{
    String birdName;
    public NonFlyingBirds(String name){
        this.birdName = name;
    }
    public void cannotFly(){
        System.out.println(birdName + " cannot fly");
    }
}
