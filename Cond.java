import java.util.*;
public class Cond
{
    public static void main(String[] args) {
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of the a and b");
        a= sc.nextInt();
        b=sc.nextInt();
        if (a>b)
        {
            System.out.println("a is grether than b");
        }
        else{
            System.out.println("b is greather than a ");
        }
    }
}
