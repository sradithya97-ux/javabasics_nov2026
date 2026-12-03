public class WrapperClass {
    public static void main(String[] args) {

        //Boxing- convert primitive datatypes into object
        int num=10;
        Integer numobj=Integer.valueOf(num) ;
        System.out.println(numobj);

        double d=100.785;
        Double dobj= Double.valueOf(d);
        System.out.println(dobj);

        //Unboxing- convert objects into primitive data types
        Integer obj1= Integer.valueOf(20);
        int num1= obj1.intValue();
        System.out.println(num1);

        double d1= dobj.doubleValue();
        System.out.println(d1);

        //Wrapper class method string-> any datatype except char
        String s="200";
        int s1= Integer.parseInt(s);
        System.out.println(s1);

        String sd= "500.478";
        double sd1= Double.parseDouble(sd);
        System.out.println(sd1);


        //Any datatype to string
        int si= 52;
        String si1=String.valueOf(si);
        System.out.println(si1);

    }
}
