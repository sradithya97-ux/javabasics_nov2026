class Animal{
    int count=2;
    void sound(){
        System.out.println("Animal makes sound");
    }
    void eat(){
        System.out.println("Animal eats");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}

public class MethodOverriding_example {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        a.eat();
        System.out.println("Count: " + a.count);
    }
}
