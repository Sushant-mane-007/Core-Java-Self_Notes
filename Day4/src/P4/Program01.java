package P4;

import java.util.Scanner;

public class Program01 {
    public static void main(String[] args) {
        Person p  ;
        p= new Employee();
        Scanner sc = new Scanner(System.in);
        p.accept(sc);
        p.display();

         if(p instanceof Student){
             Student s =(Student) p ;
             s.accept(sc);
            s.calculatePercentage();
         }

//        if(p instanceof Student)
//            Student s = (Student) p;
//
//            s.accept(sc);
//            s.calculatePercentage();



    }
}
