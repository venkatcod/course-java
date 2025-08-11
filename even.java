import java.util.*;
public class even {
    public static void main(String[] args) {
        System.out.println("enter the value");
        int a;
        Scanner sc = new Scanner(System.in);
        a=sc.nextInt();

        if (a%2==0)
        {
            System.out.println("It is a even number");

        }
        else
        {
            System.out.println("It is not a even numbers");
        }
    }
}
