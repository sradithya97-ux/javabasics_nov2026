//Abstract class declared with the abstract keyword. It can have abstract methods (without body) and
// concrete methods (with body). Abstract class cannot be instantiated, but it can be subclassed.
// The subclass must provide implementation for all the abstract methods of the abstract class.
abstract class Animals {
    abstract void sound();

    public void sleep() {
        System.out.println("Animal sleeps");
    }
}

class Dogs extends Animals {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animals {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class AbstractMethods_examples {
    public static void main(String[] args) {
        Animals a1 = new Dogs();
        a1.sound();
        a1.sleep();
        Animals a2 = new Cat();
        a2.sound();
        a2.sleep();
    }
}
