public class binary
{
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6,7};
        int ind=-1;
        int target=6;
        int low=0;
        int high=arr.length-1;
        for(; low<=high ;)
        {
            int mid=(low+high)/2;
            if(arr[mid]==target){
                ind=mid;
                break;
            }else if (arr[mid]<=target){
                low=mid+1;

            }else {
                high=mid-1;
            }
        }
        System.out.println(ind);
    }
}