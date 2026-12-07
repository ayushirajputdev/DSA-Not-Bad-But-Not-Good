package BinarySearch;

public class CountNumberOfOccurence {
    static int occurence(int []arr,int target,boolean a){
        int bound =-1;
        int low=0,high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                bound=mid;
                if(!a){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }

            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return bound;
    }
    static int countOccurrences(int[] arr, int target) {

        int count1=occurence(arr,target,true);
        if(count1==-1){
            return 0;
        }
        int count2=occurence(arr,target,false);
        return count2-count1+1;

    }

    public static void main(String[] args) {
        int []nums={0, 0, 1, 1, 1, 2, 3};
        int target=1;
        int count=countOccurrences(nums,target);
        System.out.print("the number of target present is "+count);
    }
}
