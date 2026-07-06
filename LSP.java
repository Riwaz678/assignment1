
class Bird {
    public void eat() {
        System.out.println("Bird is eating");
    }
}

class FlyingBird extends Bird {
    public void fly() {
        System.out.println("Flying...");
    }
}

class Sparrow extends FlyingBird {
    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Penguin extends Bird {
    public void swim() {
        System.out.println("Penguin is swimming");
    }
}

 class Main {

    public static void letBirdFly(FlyingBird bird) {
        bird.fly();
    }

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();

        letBirdFly(sparrow);   // ✅ Works

        penguin.eat();         // ✅ Works
        penguin.swim();        // ✅ Works

        // letBirdFly(penguin); // Compile-time error
    }
}
