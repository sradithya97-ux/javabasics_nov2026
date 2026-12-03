public class MethodOverloading {
    //method with same name but different parameters
    public static int addNumbers(int a, int b){
        return a+b;
    }
    public static double addNumbers(double a, double b){
        return a+b;
    }
    public static int addNumbers(int a, int b, int c){
        return a+b+c;
    }

    public static void main(String[] args) {
        System.out.println(addNumbers(10, 20));
        System.out.println(addNumbers(10.5, 20.5));
        System.out.println(addNumbers(10, 20, 30));
    }
}
