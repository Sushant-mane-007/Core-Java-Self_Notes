package P1;

public class Program01 {
    public static void main(String[] args) {
        Employee arr[] = new Employee[5];
        Employee e1= new Employee();
        arr[0] = new Employee(12,"sam",234121);
        arr[1] = new Employee(13,"sid",774121);
        arr[2] = new Employee(14,"om",255121);
        arr[3] = new Employee(15,"adii",434121);
        arr[4] = new Employee(16,"saii",2784121);
        System.out.println("Employee data is  : ");
        for(int i = 0 ; i < arr.length; i++){
          System.out.println(arr[i].getEmpId() +  " "  + arr[i].getName()+ " " + arr[i].getSalary());
        }




    }
}
