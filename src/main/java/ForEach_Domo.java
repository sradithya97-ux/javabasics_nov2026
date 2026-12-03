import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ForEach_Domo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("adithya");
        names.add("nithin");
        names.add("kiran");
        names.add("john");

        System.out.println(names);
        names.forEach(n-> System.out.println(n));

        ArrayList <Integer> list2= new ArrayList<>();
        list2.add(10); list2.add(20);list2.add(140);list2.add(15); list2.add(30);list2.add(10);
        list2.forEach(n->{
            System.out.println(n*2);
        });

        //Demo with map
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Asha", 25);
        ages.put("Ravi", 30);
        ages.forEach((name, age)->{
            System.out.println(name + " ," +age);
        });

    }
}
