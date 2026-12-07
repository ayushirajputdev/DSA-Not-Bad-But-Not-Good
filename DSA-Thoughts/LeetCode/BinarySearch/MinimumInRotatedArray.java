package BinarySearch;

public class MinimumInRotatedArray {
    static int findmin(int [] nums,int low,int high,int ans){
        for(int i=low;i<=high;i++){
            if(nums[i]<ans){
                ans=nums[i];
            }
        }
        return ans;
    }
    static int findMin(int[] nums) {
        int low=0;
        int ans=nums[0];
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]<=nums[low]){
                ans=findmin(nums,low,mid,ans);
                low=mid+1;

            }
            else{
                ans=findmin(nums,mid,high,ans);
                high=mid-1;
            }
        }
        return ans;


    }

    public static void main(String[] args) {
        int []nums={4, 5, -6, 7, 0, 1, 2, 3};
        int ans=findMin(nums);
        System.out.println("The minimum among all the elements is "+ans);
    }
}
