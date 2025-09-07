package P4;

public class Program01 {
    public static void main(String[] args) {
        int[] arr = new int[5];
        arr[0] = 13;
        arr[1] = 12;
        arr[2] = 11;
        arr[3] = 21;
        arr[4] = 43;

        for(int i = 0 ; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for(int j : arr) {
            System.out.println( j);
        }

    }
}
