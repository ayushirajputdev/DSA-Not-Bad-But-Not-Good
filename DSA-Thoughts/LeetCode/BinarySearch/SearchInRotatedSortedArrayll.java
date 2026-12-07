package BinarySearch;

public class SearchInRotatedSortedArrayll {
    static int search(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]==nums[low]&&nums[mid]==nums[high]){
                low++;
                high--;
                continue;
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
        int []nums={3,3,1,2,3,3,3,3};
        int target=1;
        int ans=search(nums,target);
        System.out.println("the answer is "+ans);

    }
}
