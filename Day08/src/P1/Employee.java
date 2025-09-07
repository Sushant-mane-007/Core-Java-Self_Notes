package P1;

import java.util.Comparator;

public class Employee implements Comparable<Employee> {
    private int id;
    private String s;
    private  double s1;


    public Employee(int id, String s, double s1) {
        this.id = id;
        this.s = s;
        this.s1 = s1;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", s='" + s + '\'' +
                ", s1=" + s1 +
                '}';
    }

    @Override
    public int compareTo(Employee o) {
        return this.id-o.id;
//        return Double.compare(this.s1,o.s1);

    }
}
