package P2;

import java.util.Scanner;

public class Student extends  Person {

    private int rollNO;
    private double marks;

     public Student(int rollNO, double marks, String name ,int mobile) {
         super(name,mobile);
         this.rollNO = rollNO;
         this.marks = marks;

    }

    public Student() {
    }

    public void acceptStu(Scanner sc){
        System.out.println("enter the student details : ");
        System.out.println("enter marks : ");
        marks = sc.nextDouble();
        System.out.println("enter rollNo : ");
        rollNO = sc.nextInt();
        acceptP(sc);
    }

    public void display(){
         System.out.println("Studnet details are : ");
        System.out.println(this.rollNO + " " + this.getName()  );
        displayP();
     }


    public int getRollNO() {
        return rollNO;
    }

    public void setRollNO(int rollNO) {
        this.rollNO = rollNO;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }
}
