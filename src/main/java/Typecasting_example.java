public class Typecasting_example {
    public static void main(String[] args) {
        //Implicit casting : convert smaller datatype-> larger
        int num=52;
        double d= num;
        System.out.println("Double value is : " +d);


        //explicit casting: lrger datatype-> smaller
        double d1= 633.124;
        int num1= (int)d1;
        System.out.println("Integer value is: " +num1);

    }
}
