package P2;

import java.util.Arrays;
import java.util.Comparator;

public class Program01 {
    public static void display(Employee e[]){
        for(Employee ee :e){
            System.out.println(ee);
        }
    }
    public static void main(String[] args) {
         Employee arr[] = new Employee[5];
        arr[0] = new Employee(5, "Mukesh", 20000);
        arr[1] = new Employee(3, "Anil", 40000);
        arr[2] = new Employee(1, "Ram", 50000);
        arr[3] = new Employee(4, "Ramesh", 30000);
        arr[4] = new Employee(2, "Suresh", 10000);

        System.out.println("Before Sorting");
        display(arr);

        class EmpCompare implements Comparator<Employee>{

            @Override
            public int compare(Employee o1, Employee o2) {
                return o1.getS().compareTo(o2.getS());
            }
        }
        EmpCompare ec = new EmpCompare();
        Arrays.sort(arr,ec);
        System.out.println("After Sorting");
        display(arr);

    }
}
