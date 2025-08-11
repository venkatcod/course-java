import java.util.*;
public class Ello
{
    public static void main(String[] args) {
        System.out.println("enter the score");
        Scanner sc= new Scanner(System.in);
         int score =sc.nextInt();
        if(score >=90)
        {
            System.out.println("A grade");
        } else if (score >=80)
        {
            System.out.println(" B is grade");

        } else if (score >=70)
        {
            System.out.println(" c is grade ");
        }
        else
        {
            System.out.println(" d is grade");
        }

    }
}