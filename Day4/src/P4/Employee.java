package P4;

import java.util.Scanner;

public class Employee  extends  Person{
    int empId;
    double salary;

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

    public Employee() {
    }

    public Employee(int empId, double salary) {
        this.empId = empId;
        this.salary = salary;
    }
    public void display(){
        System.out.println("Employee details are : ");
        System.out.println(empId + " "  +salary);

    }

    public void accept(Scanner sc){
        System.out.println("Enter the salary :");
        salary = sc.nextDouble();
        System.out.println("Enter the empid :");
        empId = sc.nextInt();
    }
    public void calTotSalary(){
        System.out.println("Total salary :" +  (salary+500));

    }
}
