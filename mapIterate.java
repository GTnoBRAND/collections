import java.util.*;

public class mapIterate {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("1", "one");
        map.put("2", "two");
        map.put("3", "three");
        map.put("four", "4");

        Iterator<String> it = map.keySet().iterator();
        while(it.hasNext()){
            System.out.println(it.next());
            System.out.println(map.get(it.next()));
        }

        //for each loop iteration
        for(String element : map.keySet()){
            System.out.println(element);
        }

        //straem api iteration
        map.entrySet().stream().forEach((Map.Entry<String, String> entry)->{
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        });
    }
}
