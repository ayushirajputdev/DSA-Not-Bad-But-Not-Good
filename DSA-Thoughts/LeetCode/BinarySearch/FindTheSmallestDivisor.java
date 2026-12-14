package BinarySearch;



public class FindTheSmallestDivisor {
    static int smallestDivisor(int[] nums, int limit) {
        int max=0;
        for (int num : nums) {
            if (max < num) {
                max = num;
            }
        }
        if(limit<nums.length){
            return -1;
        }
        int low=1,high=max;
        int ans=0;
        while(low<=high){
            int sum=0;
            int mid=low+(high-low)/2;
            for(int i=0;i<nums.length;i++){
                sum+=(int)Math.ceil((double)(nums[i])/mid);
            }
            if(sum<=limit){
                ans=mid;
                high=mid-1;

            }
            else{
                low=mid+1;

            }

        }

        return ans;

    }

    public static void main(String[] args) {
        int [] nums = {1, 2, 3, 4, 5};
        int limit = 8;
        System.out.println(smallestDivisor(nums,limit));
    }
}
