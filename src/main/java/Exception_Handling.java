public class Exception_Handling {
    public static void main(String[] args) {
        try{
            int result=10/0;
            System.out.println(result);
        }catch (Exception e){
            System.out.println("Canot divisible by zero : " +e.getMessage());
        }finally {
            System.out.println("Cleanup task");
        }


        //throw:throw lets you create and trigger an exception yourself.
        int age=19;
        if (age<18){
            throw new IllegalArgumentException("Age must be 18 or above");
        }else {
            System.out.println("age: " +age);
        }
    }
}
