package P3;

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
        this(12,32,11);// const chaining
        System.out.println("Inside parameterless  Constructor");

    }

    void display(){
        System.out.println("Date is : " + day +"/"+month+"/"+year);
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
