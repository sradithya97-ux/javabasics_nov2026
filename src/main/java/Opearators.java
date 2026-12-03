public class Opearators {
    public static void main(String[] args) {
        System.out.println("Arithmetic operator");
        int a = 10, b = 20;
        System.out.println(("a+b = " + (a + b)));
        System.out.println("a-b = " + (b - a));
        System.out.println("a*b = " + (a * b));
        System.out.println("b/a = " + (b / a));
        System.out.println("b%a = " + (b % a));

        System.out.println("Relational/comparison operator");
        System.out.println("a>b :" + (a > b));
        System.out.println("a<b :" + (a < b));
        System.out.println("a==b :" + (a == b));
        System.out.println("a!=b :" + (a != b));
        System.out.println("a>=b :" + (a >= b));
        System.out.println("a<=b :" + (a <= b));

        System.out.println("Logical operator");
        boolean x = true, y = false;
        System.out.println(("x && y = " + (x && y)));
        System.out.println("x || y = " + (x || y));
        System.out.println("!x = " + (!x));
        System.out.println("!y = " + (!y));

        System.out.println("Increment/Decrement operator");
        //post and pre increment
        int c = 10;
        int c1 = c++;
        System.out.println("c1 = " + c1);
        System.out.println("c = " + c);
        int c2 = ++c;
        System.out.println("c2 = " + c2);
        System.out.println("c = " + c);

        System.out.println("Assignment operator");
        int d = 10;
        d += 5;
        System.out.println("d = " + d);
        System.out.println("d -= 5 = " + (d -= 5));
        System.out.println("d *= 5 = " + (d *= 5));
        System.out.println("d /= 5 = " + (d /= 5));
        System.out.println("d %= 5 = " + (d %= 5));


    }


}
