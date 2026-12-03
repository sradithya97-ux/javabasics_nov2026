class Vehicle {
    int speed;
    String color;

    public void start(){
        System.out.println("vehicle is starting");
    }

    Vehicle(int speed, String color){
        this.speed= speed;
        this.color= color;
        System.out.println("Vehicle constructor is called");

    }

}

class Car extends Vehicle{
    public void openDoor(){
        System.out.println("Car door is opened");
    }
    Car(){
        super(100, "Red");

        String s1 = +super.speed + " " + super.color;
        System.out.println("Car constructor is called:  "+ s1);
    }
}
public class Inheritance_examples {
    public static void main(String[] args) {
        Car c= new Car();
        c.openDoor();// method from the child class
        c.start();// method from the parent class

    }
}
