public class binarydup {
    public static void main(String[] args) {
        int[] array={1,2,3,4,5,6,7,8,9};
        int temp= -1;
        int target=8;
        int low=0;
        int high=array.length-1;
        for(; low<= high ;)
        {
          int  mid=(low+high)/2;
            if(array[mid]==target){
                temp=mid;
                break;
            }
            else if(array[mid]<=target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }

            
        }
        System.out.println(temp);
    }
    
}
