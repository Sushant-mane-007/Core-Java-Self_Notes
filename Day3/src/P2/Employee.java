package P2;

public class Employee {
    //Field Initialization
    private int empId =12;
    private String name ;
    private double salary;

    //Object Initialization
    {
        this.name = "ram";
    }
    public Employee(int empId,String name, double salary) {
        this.name = name;
        this.salary = salary;
        this.empId = empId;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public Employee() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }
}
