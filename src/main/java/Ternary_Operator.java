public class Ternary_Operator {
    public static void main(String[] args) {
        System.out.println("Ternary operator");
        int e = 10, f = 20;
        int max = (e > f) ? e : f;
        System.out.println("max = " + max);

        //example 2
        int age = 20;
        String result = (age >= 18) ? "Eligible to vote " : "not eligible";
        System.out.println("result = " + result);

        //even or odd
        int num = 15;
        String result1 = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println("result1 = " + result1);

        int marks=85;
        String grade =(marks>=80)? "A"
                :(marks>=70)? "B"
                :(marks>=60)? "C"
                :(marks>=50)? "D"
                :"F";
        System.out.println("grade = " + grade);

    }
}
