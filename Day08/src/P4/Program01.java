package P4;

import java.util.ArrayList;
import java.util.Collection;

public class Program01 {
    public static void main(String[] args) {
        Collection<Employee> arr = new ArrayList<>();
        arr.add(new   Employee(5, "Mukesh", 20000));
        arr.add(new   Employee(3, "Anil", 40000));
        arr.add(new   Employee(1, "Ram", 50000));
        arr.add(new   Employee(4, "Ramesh", 30000));
        arr.add(new   Employee(2, "Suresh", 10000));

        for (Employee e:arr)
            System.out.println(e);

        Employee e1 = new Employee(5);

        System.out.println("e1 contains emp with 5 : "+arr.contains(e1));

        Employee e2 = new Employee(99);
        System.out.println("e2 contains emp with 5 : "+arr.contains(e2));


    }
}
