
import java.util.*;
public class sets {
    public static void main(String[] args) {
        //Sets are unordered collection of unique elements
        //** Duplicate elements not allowed */
        Set<String> set = new HashSet<>();
        set.add("1");
        set.add("2");
        set.add("3");

        // set.remove("2");

        //clears the set(makes empty)
        // set.clear();


        // set.removeAll(Set.of("1", "2", "3","6", "8", "9"));

        //Retain all the same elements inthose sets
        //set.retainAll(Set.of("1","2"));

        int size = set.size();

        //checks if set is empty
        boolean isEmpty = set.isEmpty();

        //checls if that particular element is in the set
        boolean contains = set.contains("1");
        boolean contains2 = set.contains("2"); 

        //convert java set into a list
        List<String> list = new ArrayList<>();
        list.addAll(set);
        System.out.println(set);
        
    //---------------------------------------------------------------------------

        Set<String> set2 = new HashSet<>();

        set2.add("hi");
        set2.add("world");

        System.out.println(set2);

        for(String element : set2){
            System.out.println(element);
        }

    //---------------------------------------------------------------------------

        //we can create a set using set.of()
        Set<String> set3 = Set.of("good", "day"); //always random order
        System.out.println(set3);

        set3.stream().forEach(element->{
            System.out.println(element);
        });
    
    //---------------------------------------------------------------------------
        //TreeSet provides ordering by type
        Set<String> tree = new TreeSet<>();

        tree.add("new");
        tree.add("value");

        // System.out.println(tree);

        //iterate
        Iterator<String> it = tree.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
