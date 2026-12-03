import java.util.ArrayList;
import java.util.Iterator;

public class Iterator_example {
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(15);
        list.add(25);

        //using iterator to iterate through the list
        Iterator<Integer>itr= list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }

}
