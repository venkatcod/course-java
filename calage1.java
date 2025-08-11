import java.util.*;
import java.time.*;
public class calage1 
{
    private String Date_Of_Birth;
    private String Current_Date;
    void set_DOB(String dob)
    {
        Date_Of_Birth=dob;
    }
    void set_Current_Date(String cdate)
    {
        Current_Date=cdate;
    }
    double get_Age()
    {
        LocalDate today=LocalDate.parse(Current_Date);
        LocalDate dob =LocalDate.parse(Date_Of_Birth);
        Period diff=Period.between(dob, today);
        return diff.getYears()+(diff.getMonths()*0.1);
    }
    public static void main(String... args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the date of birth(dd/mm/yyyy)");
        String dob=sc.nextLine();
        String[] ddmmyyy=dob.split("/");
        int day=Integer.parseInt(ddmmyyy[0]);
        int month=Integer.parseInt(ddmmyyy[1]);
        int year=Integer.parseInt(ddmmyyy[2]);
        if(month<1||month>12||day<1||day>31||year>2024)
        {
            System.out.println("invalid date");
        }
        else if(month==2)
        {
            if((year%4==0)&&(year%100!=0)||(year%400==0))
            {
                if(day>29)
                {
                    System.out.println("invalid date");
                }
                else if(day>28)
                {
                    System.out.prinltn("invlaid date");
                }
                else
                {
                    calage1 c= new calage1();
                    LocalDate db=LocalDate.of(year,month,day);
                    LocalDate CurrentDate=LocalDate.now();
                    c.set_DOB(db.toString());
                    c.set_Current_Date((CurrentDate.toString()));
                    System.out.println("Age up to till date is" +c.get_Age()+"Years");
                }
            }
        }
    }
}
