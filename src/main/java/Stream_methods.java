import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Stream_methods {
    public static void main(String[] args) {
        //Filter method
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(16);
        list.add(13);
        //even numbers and numbers greater than 15
        List<Integer> even = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(even);

        List <Integer> newList= list.stream().filter(n-> n>15).collect(Collectors.toList());
        System.out.println(newList);

        //map() method
        List<Integer> mulList= list.stream().map(n->n*2).collect(Collectors.toList());
        System.out.println(mulList);

        //count and reduce method
        int sum=list.stream().reduce(0, (a,b)-> b=a+b);
        System.out.println(sum);

        int cnt= (int) list.stream().filter(n->n>15).count();
        System.out.println(cnt);



    }
}
