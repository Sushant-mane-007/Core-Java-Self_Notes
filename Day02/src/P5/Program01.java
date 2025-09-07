package P5;

public class Program01 {
    public static void main(String[] args) {
        int arr[][] =  new int[2][3];
        arr[0][0]= 1;
        arr[0][1]=2 ;
        arr[0][2]=3 ;
        arr[1][0]=45 ;
        arr[1][1]=547 ;
        arr[1][2]=77 ;

        for(int i = 0 ; i  < arr.length; i++){
            int size = arr[i].length;
            for(int j = 0 ; j< size ; j++){
                System.out.println(arr[i][j]);
            }
        }

        for(int e[] : arr){
            for(int ele : e ){
                System.out.println(ele);
            }
        }





    }
}
