package P4;

import java.util.Scanner;

public class Student extends Person {

    private int rollNO;
    private double marks;

     public Student(int rollNO, double marks, String name ,int mobile) {
         super(name,mobile);
         this.rollNO = rollNO;
         this.marks = marks;

    }

    public Student() {
    }

    // method overriding
    // defining the method of the super class once again in the
    // subclass with same name and signature
    // overriden method of sub class hides the implementation of super class method
    @Override
    public void accept(Scanner sc){
        System.out.println("enter the student details : ");
        System.out.println("enter marks : ");
        marks = sc.nextDouble();
        System.out.println("enter rollNo : ");
        rollNO = sc.nextInt();
        super.accept(sc);// to unhide the implementation we use super keyword

    }

    public void display(){
         System.out.println("Studnet details are : ");
        System.out.println(this.rollNO + " " + this.marks  );

     }


     public void calculatePercentage(){
         System.out.println("your percentage are : " + ((marks/100)*3));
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
