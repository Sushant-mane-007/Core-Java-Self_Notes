package P1;

import java.util.Scanner;

public class Vehicle {
    String vechNo;
    String brand;

    public Vehicle(String vechNo, String brand) {
        this.vechNo = vechNo;
        this.brand = brand;
    }

    public Vehicle(){
    }

    @Override
    public String toString() {
        return "P1.Vehicle{" +
                "vechNo='" + vechNo + '\'' +
                ", brand='" + brand + '\'' +
                '}';
    }
    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the vechNo");
        this.vechNo = sc.next();
        System.out.println("Enter the brand of the vehicle");
        this.brand = sc.next();
    }

    void display(){
        System.out.println("P1.Vehicle details are : ");
        System.out.println(vechNo + " " + brand);

    }


}

