package BinarySearch;

public class SearchInRotatedSortedArray {
    static int search(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[low]<=nums[mid]){
                if(nums[mid]>=target&&nums[low]<=target){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            else{
                if(nums[mid]<=target&&nums[high]>=target){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        int []nums={4,5,6,7,0,1,2};
        int target=0;
        int answer=search(nums,target);
        System.out.println("the required index is "+answer);

    }
}
