public class demo2 {
    public static void main(String[] args) {
        int[] arr={20,39,49,93,27,45,23,56,24};
        int target=24;
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==target){
                System.out.println(i+" ");
            }
        }
    }
    
}
