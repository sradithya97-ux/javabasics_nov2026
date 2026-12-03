public class Methods_examples {
    //method without return type and without parameters
    public static void sayHello(){
        System.out.println("Hello");
    }
    //method with return type and without parameters
    public static int addNumbers(){
        int a=10 ,b=20;
        return a+b;
    }

    //method with return type and with parameters
    public static int multiplyNumbers(int a, int b){
        return a*b;
    }

    //method without return type and with parameters
    public static void printName(String name){
        System.out.println("Name: " + name);
    }
    public static void main(String[] args) {
        sayHello();
        printName("Adithya");
        System.out.println(addNumbers());
        System.out.println(multiplyNumbers(5, 10));

    }



}
