package solid_principles.liskov_substitution;

public class Birds {
    static void main() {
        // The parent Bird becomes interface.
        // In birds we'll be having birds that fly and birds that cannot fly.
        // So for flyingBirds there is another class and for
        // non flying birds there is another class.
        FlyingBirds peacock = new FlyingBirds("Peacock");
        NonFlyingBirds ostrich = new NonFlyingBirds("Ostrich");
        peacock.canFly();
        ostrich.cannotFly();

    }
}
