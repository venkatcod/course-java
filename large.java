import java.util.*;
public class large
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.println("enter the a, b, and c values");
        if((a>b)&&(a>c))
        {
            System.out.println("a is bigger ");
        }
        else if ((b>c)&& (b>a))
        {
            System.out.println(" b is bigger that all theree values");

        }else
        {
            System.out.println(" c is bigger thatn the all three values");
        }
    }
}