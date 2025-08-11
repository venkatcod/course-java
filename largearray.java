import java.util.*;
public class largearray {

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the size of the elemnts");
    int size = sc.nextInt();
    int[] array= new int[size];
    int max=0;
    for(int i=0;i<size;i++)
    {
        array[i]=sc.nextInt();
    }
    for(int i=0;i<size;i++)
    {
        if (array[i]>max)
        {
            max=array[i];
        }
    }
    System.out.println("the lagesth is the "+max);
}

}