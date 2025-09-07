package P1;

// employee has-a dateofjoining
// employee has-a vehicle
// Depenedent
public class Employee {
    int empId;
    String name;
    double salary;
    Date d;  //Association(Composition) P1.Date of joining
    Vehicle v;

    public Employee(){
        d= new Date();
    }

    public Employee(int empId, String name, double salary, int day, int month, int year) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        this.d = new Date(day,month,year);
    }

    void inputVech(){
        v = new Vehicle();
        v.accept();
    }

    void display (){
        System.out.println("P1.Employee details are  : ");
        System.out.println("P1.Employee id  : "+ empId);
        System.out.println("P1.Employee name  : "+ name);
        System.out.println("P1.Employee salary  : "+ salary);
        System.out.println("P1.Employee P1.Date of joining is   : "  + d.toString());
        if(v != null)
            System.out.println(v);


    }

}
