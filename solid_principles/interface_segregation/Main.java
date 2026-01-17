package solid_principles.interface_segregation;

public class Main {
    static void main() {
        // Human can do both works -> eating and working
        // but robot cannot do
        // this leads to interface segregation
        Human human = new Human("Saishiva");
        Robot robot = new Robot("Alexa");
        human.canEat();
        human.canWork();
        robot.canWork();
    }
}
