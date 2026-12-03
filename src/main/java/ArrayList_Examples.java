import java.util.ArrayList;
import java.util.Collections;

public class ArrayList_Examples {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList();
        //adding elements to the list
        list.add("Adithya");
        list.add("maya");
        list.add("Ravi");
        list.add("nayomi");
        list.add("Adithya");
        list.add(null);
        System.out.println(list);

        //removing elements from the list
        list.remove(null);
        System.out.println(list);

        //getting elements from the list
        System.out.println(list.get(3));

        //getting the size of the list
        System.out.println(list.size());

        //checking if the list contains an element
        System.out.println(list.contains("maya"));
        //checking if the list is empty
        System.out.println(list.isEmpty());

        //iterating through the list
        for(String str: list){
            System.out.println(str);
        }

        ArrayList <Integer> list2= new ArrayList<>();
        list2.add(10); list2.add(20);list2.add(140);list2.add(15); list2.add(30);list2.add(10);

        //sorting the list
        Collections.sort(list2);
        System.out.println(list2);

        //reverse
        Collections.reverse(list2);
        //shuffle
        Collections.shuffle(list2);
        //finding max and min
        System.out.println(Collections.max(list2));
        System.out.println(Collections.min(list2));

        //finding frequency of an element
        System.out.println(Collections.frequency(list2, 10));




    }
}
