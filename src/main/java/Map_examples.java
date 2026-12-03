import java.util.HashMap;
import java.util.Map;

public class Map_examples {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Adithya", 80);
        map.put("nithin", 52);
        map.put("john", 56);
        map.put("Miya", 87);
        System.out.println(map);
        map.put("nithin", 90);
        System.out.println(map);

        System.out.println(map.get("Adithya"));
        System.out.println(map.keySet());
        for (String str : map.keySet()) {
            System.out.println(str + " : " + map.get(str));
        }

        //containsKey() and containsValue()
        System.out.println(map.containsKey("Adithya"));
        System.out.println(map.containsValue(55));

        //remove() and size()
        map.remove("Miya");
        System.out.println(map.size());
        System.out.println(map);

        //Iterating over values
        for (Integer m : map.values()) {
            System.out.println(m);
        }

        //entry set
        for(Map.Entry<String, Integer> entry: map.entrySet()){
            String name= entry.getKey();
            Integer marks= entry.getValue();
            System.out.println(name + " : " +marks);
        }


    }
}
