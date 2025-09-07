package P6;

public class Program01 {
    public static void main(String[] args) {
        String s1 = "13";
        String s2 = "233";

        // convert the String to int type
        int num1  = Integer.parseInt(s1);//un-Boxing
        int num2  = Integer.parseInt(s2);
        System.out.println(num1);
        System.out.println(num2);

        //converting premitive type to non-primitive type
        int num = 21;
        Integer i ;//Reference(Non Primitive) type
        i = new Integer(num);// boxing
        System.out.println(i);

        Integer i2 =  num;//auto-boxing

    }
}
