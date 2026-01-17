package solid_principles.liskov_substitution;

public class FlyingBirds implements Bird{
    String birdName;
    public FlyingBirds(String bird){
        this.birdName = bird;
    }
    public void canFly(){
        System.out.println(birdName + " can fly.");
    }
}
