package Lib;

public class MyData 
{
    private int day;
    private int month;
    private int year;
    public int getDay() 
    {
        return day;
    }
    public int getMonth()
    {
        return month;
    }
    public int getYear()
    {
        return year;
    }
    public void setDay(int day)
    {
        this.day = day;
    }
    public void setMonth(int month)
    {
        if(month >= 1 && month <=12)
        {
            this.month = month;
        }
        else System.out.println("Can't set");
    }
    public void setYear(int year)
    {
        this.year  = year;
    }
    public void setDate(int day,int month,int year)
    {
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public String toString()
    {
        return day + "/" + month + "/" + year;
    }
        
}
