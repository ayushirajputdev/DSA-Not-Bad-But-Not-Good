package BinarySearch;

public class FirstAndLastOccurence {
    static int lowerbound(int []nums,int target){
        int low=0,high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(nums[mid]>target){
                high=mid-1;

            }
            else{
                low=mid+1;
            }
        }
        return ans;

    }
    static int upperbound(int []nums,int target){
        int low=0,high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                ans=mid;
                low=mid+1;
            }
            else if(nums[mid]>target){
                high=mid-1;

            }
            else{
                low=mid+1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int []nums={5,7,7,8,8,10};
        int target=8;
        int []n={lowerbound(nums,target),upperbound(nums,target)};
        for(int i=0;i<n.length;i++){
            System.out.print(n[i]+" ");
        }
    }

}
