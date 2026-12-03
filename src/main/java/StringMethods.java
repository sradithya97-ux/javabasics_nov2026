public class StringMethods {
    public static void main(String[] args) {
        String s= "Hello java";
        //length() method
        System.out.println("length of string : " + s.length());

        //charAT() method
        System.out.println("character at index 4 : "+ s.charAt(4));

        //concat() method
        System.out.println("caoncatenated string : " + s.concat(" programming"));

        //contains() method
        System.out.println("Does string contins java : " + s.contains("java"));

        //equals() method
        System.out.println("Does string equals Hello java : " + s.equals("Hello java"));

        //equalsIgnoreCase() method
        System.out.println("Does string equalsIgnoreCase hello java : " + s.equalsIgnoreCase("hello java"));

        //indexOf() method
        System.out.println("index of j : " + s.indexOf('j'));

        //isEmpty() method
        System.out.println("Is string empty : " + s.isEmpty());

        //replace() method
        System.out.println("replaced striong : " +s.replace('j', 'J'));

        //substring() method
        String s2="Automation";
        System.out.println("Substring of string :" +s2.substring(4));
        System.out.println("Substring of string : " +s2.substring(4,7));

        //toLowerCase() method and toUpperCase() method
        System.out.println("Lowercase string : " + s.toLowerCase());
        System.out.println("Uppercase string : " + s.toUpperCase());

        //trim() method
        String s3="   Hello java   ";
        System.out.println("Trimmed string : " + s3.trim());

        //split() method
        String s4= "Hello,java,programming,language";
        String [] arr= s4.split(",");
        System.out.println("Split string : " +arr[2]);

        for (String str: arr){
            System.out.println(str);
        }

    }
}
