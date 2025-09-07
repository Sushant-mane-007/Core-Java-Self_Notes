package P3;
class Circle{
    int  radius;
    static double pi = 3.14;

    public Circle(int radius) {
        this.radius = radius;
    }

    void display(){
        // inside the non-static methods we can access static as well as non static fields
        System.out.println("Area of circle is : " + (pi*radius*radius));
    }

    // inside static methods we can access only static fields

}
public class Program01 {
    public static void main(String[] args) {
        Circle c = new Circle(2);
        c.display();
        // static members of the class are desiged to be accessed
        // using classname and . operator
        System.out.println(Circle.pi);
        // non static members of the class are designed to be accessed
        // using object
        System.out.println(c.radius);
    }
}
