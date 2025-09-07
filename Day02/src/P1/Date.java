package P1;

public class Date {
    private int day;
    private int month;
    private int year;

    //paramtetarised const
    public Date(int day, int year, int month) {
        System.out.println("Inside  parameterized Constructor");

        this.day = day;
        this.year = year;
        this.month = month;
    }
    //parameterless const
    public Date(){
        System.out.println("Inside parametarized  Constructor");
        this.day = 13;
        this.year = 2025;
        this.month = 11;
    }

    void display(){
        System.out.println("Date is : " + day +"/"+month+"/"+year);
    }

}
