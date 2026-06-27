
import java.util.*;

public class lists {
    
    public static void main(String[] args){

        //*Lists are ordered collection, they store data in the ordered form. 
        // You can access any value by its index, get first/last element
        // You can add same element to the list more than once */
        List<String> list = new ArrayList<>();

        list.add("1");
        list.add("2");
        list.add("3");

        //remove first element of teh list
        //list.removeFirst();
        
        //iterate with iterator
        Iterator<String> iterate = list.iterator();
        while(iterate.hasNext()){
            System.out.println(iterate.next());
        }

        System.out.println(list);
    }
}
