package P1;

import java.util.Scanner;

public class Program01 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        Employee e = new Employee(12,"sam",76432,21,12,2025);
        e.inputVech();
        e.display();

    }
}
