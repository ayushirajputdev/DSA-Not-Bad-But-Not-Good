package BinarySearch;

public class FindRotationCount {
    static int findmin(int [] nums,int low,int high,int ans){
        for(int i=low;i<=high;i++){
            if(nums[i]<nums[ans]){
                ans=i;
            }
        }
        return ans;
    }
    static int findKRotation(int nums[]) {
        // Code here
        int low=0;
        int high=nums.length-1;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]>=nums[low]){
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
        int []nums={5, 6, 1, 2, 3, 4};
        int ans=findKRotation(nums);
        System.out.println("the number of rotations is "+ans);
    }
}
