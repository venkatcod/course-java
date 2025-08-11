import java.util.*;
public class funadd
{
    static Scanner sc = new Scanner(System.in);
   public static void main(String[] args) {
       int sum =add();
       System.out.println(sum);
   }
   static int add()
   {
     int a = sc.nextInt();
     int b = sc.nextInt();
     int c = sc.nextInt();
     return a+b+c;
   }
}