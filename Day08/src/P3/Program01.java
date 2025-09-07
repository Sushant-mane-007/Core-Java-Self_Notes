package P3;

import java.util.ArrayList;
import java.util.Collection;

public class Program01 {
    public static void main(String[] args) {
        Collection<Integer> c1 =new ArrayList<>();
        c1.add(12);// add the elements in the collection
        c1.add(13);
        c1.add(14);
        System.out.println(c1);
        System.out.println(c1.size());
        //c1.clear();// removes all the elements from the collection
        System.out.println("size of c1 after clear - " + c1.size());
        System.out.println("C1 contains 10  - " + c1.contains(10));
        System.out.println("C1 removes 12  - " + c1.remove(12));

        for(Integer i:c1)
            System.out.println(i);








    }
}
