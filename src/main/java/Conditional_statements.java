public class Conditional_statements {
    public static void main(String[] args) {
        //If statement
        int age = 122;
        if (age >= 18) {
            System.out.println("Eligible to vote");
        }

        //if else statement
        int marks = 85;
        if (marks >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        //if else if statement
        int num = -2;
        if (num > 0) {
            System.out.println("Positive");
        } else if (num < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }

        //nested if statement
        int year = 2000;
//        if(year %4 ==0){
//            if(year%100==0){
//                if(year%400==0){
//                    System.out.println(year +" is a leap year");
//                }else {
//                    System.out.println(year +" is not a leap year");
//                }
//            }else{
//                System.out.println(year +" is a leap year");
//            }
//        }else{
//            System.out.println(year +" is not a leap year");
//        }

        //method 2
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }

        //switch statement
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }
    }
}