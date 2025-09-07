package P3;
class Arithmatic{
    void operations(){
        System.out.println("hello from operations");
    }

    void operations(int num1, int num2){
        System.out.println("addition of 2 number s is : "+(num1 +num2));
    }
    void operations(int num1, int num2,int num3 ){
        System.out.println("addition of 3 number s is : "+(num1 +num2+num3));
    }
    void operations(int num1, double d){
        System.out.println("addition of 2 number s is : "+(num1 +d));
    }
    void operations( double d,int num1){
        System.out.println("addition of 2 number s is : "+(num1 +d));
    }
}
public class Program01 {
    int num1;
    int num2 ;
    int num3;
    double d;
    String s;
    public static void main(String[] args) {
        Arithmatic a = new Arithmatic();
        a.operations();
        a.operations(12,12);
        a.operations(12,12,12);
        a.operations(12,54.21);
        a.operations(10, 2.5);
        a.operations(10.5, 2);

    }
}
