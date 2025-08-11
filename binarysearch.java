import java.util.Scanner;
class BinarySearch
{
    public static void main(String[] args)
    {
        int num,key,first,last,mid;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements:");
        num=sc.nextInt();
        int array[]=new int[num];
        System.out.println("Enter"+num+"integer:");
        for(int i=0;i<num;i++)
             array[i]=sc.nextInt();
        System.out.println("Enter the search value");
        key=sc.nextInt();
        first=0;
        last=num-1;
        mid=(first+last)/2;
        while(first<=last)
        {
            if(key>array[mid])
                first=mid+1;
            else if(array[mid]==key)
            {
                System.out.println(key+"found at location"+(mid+1)+" ");
                break;
            }
            else
            {
                last=mid-1;
            }
            mid=(first+last)/2;
        }
        if(first>last)
             System.out.println(key+"is not found\n");
    }
}\564 Siri