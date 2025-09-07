package P2;

class Display{
    //methods -> a function declared inside the class
    void display(){
        System.out.println("Hello world");
    }
}

public class P2 {
    // fields -> variables declared inside the class
    int num ;
    double d1 ;
    float f ;

    public static void main(String[] args) {
        Display d;// Reference -> A varaibale of a class
        d = new Display();// object of the class Time
        d.display();
    }

}
