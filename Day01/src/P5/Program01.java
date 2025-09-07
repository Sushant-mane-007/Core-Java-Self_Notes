package P5;

import java.util.Scanner;

class Time{
    int hr;
    int min;
    Scanner sc= new Scanner(System.in);
    void accept(){
        System.out.println("Enter hr");
        hr= sc.nextInt();
        System.out.println("Enter min");
        min = sc.nextInt();
    }
    void display(){
        System.out.println("TIme is " + hr + ":" + min);
    }
}
public class Program01 {
    public static void main(String[] args) {
        Time t =new Time();
        t.accept();
        t.display();

    }
}
