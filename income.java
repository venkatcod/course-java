
import java.util.*;
public class income {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int income = sc. nextInt();
        System.out.println("Enter your income salary");
        if(income <=5000)
        {
            System.out.println("no tax for the amount");
        }
        else if (income <=10000)
        {
            System.out.println(" the tax is "+(income * 0.1));
        }
        else
        {
            System.out.println("the tax is "+(income * 0.2));
        }
    }
}
