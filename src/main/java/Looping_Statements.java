public class Looping_Statements {
    public static void main(String[] args) {
        //while loop
//        int num = 1;
//        while (num < 10) {
//            System.out.println("num = " + num);
//            num++;
//        }
//
//        //do while loop print sum of 10 natural numbers
//        int sum = 0;
//        int num1 = 1;
//        do {
//            sum = sum + num1;
//            num1++;
//        } while (num1 <= 10);
//        System.out.println("sum = " + sum);

//        //for loop print even numbers from 1 to 10
//        for (int i = 1; i <= 10; i++) {
//            if (i % 2 == 0) {
//                System.out.println("Even number = " + i);
//                continue;
//            }
//        }
//        //multiplication table
//        int num2 = 5;
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(i + " * " + num2 + " = " + (i * num2));
//        }

        //count how many numbers match
//        int count = 0;
//        for (int i = 1; i <= 50; i++) {
//            if (i % 5 == 0) {
//                count++;
//            }
//        }
//        System.out.println("count = " + count);

        //leap years in a range (connects to your earlier topic)
        int year;
        for (  year =2000; year<=2060; year++){
            if((year%4==0) && (year %100 !=0) || (year%400==0)){
                System.out.println(year + " is a leap year");
        }}
    }
}
