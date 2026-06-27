import java.util.*;

public class maps {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
    
        map.put("1", "one");
        map.put("2", "two");
        map.put("3", "three");
        map.put("4", "four");

        //insertign value for the same key will rewrite the old value
        // map.put("1", "nine");

        //both key and value must be object type. 
        // if primitive type passed autoboxing will convert it into corresponding object type
        // map.put("2", 123);

        //maps does allow null key and value
        // map.put(null, "eight");
        // map.put("eight", null);

        //we can insert all the key and value of the map into another map
        // Map<String, String> map2 = new HashMap<>();
        // map2.putAll(map);

        //get the size of the map
        map.size();

        //cehck if map contains corresponding key
        map.containsKey("2");

        //check if map contains corresponding value
        map.containsValue("eight");

        //clear the map
        // map.clear();

        String oldValue = map.replace("1", "seven");
        System.out.println(oldValue);
        System.out.println(map.get("1"));


    }
}
