package P2;

import java.util.Scanner;

public class Person {
    private String name;
    private int mobile;

    public String getName() {
        return name;
    }

    public void displayP() {
        System.out.println( "Person{" +
                "name='" + name +
                ", mobile=" + mobile +
                '}');
    }
    public void acceptP(Scanner sc){
        System.out.println("enter name  : ");
          name = sc.next();
        System.out.println("enter mobile : ");
        mobile = sc.nextInt();
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMobile() {
        return mobile;
    }

    public void setMobile(int mobile) {
        this.mobile = mobile;
    }

    public Person(String name, int mobile) {
        this.name = name;
        this.mobile = mobile;
    }

    public Person() {
    }
}
