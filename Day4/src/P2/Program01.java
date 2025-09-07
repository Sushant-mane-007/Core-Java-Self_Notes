package P2;

import java.util.Scanner;

public class Program01 {
    public static void main(String[] args) {
        Student s = new Student();
        Scanner sc = new Scanner(System.in);
        s.acceptStu(sc);
        s.display();

    }
}
