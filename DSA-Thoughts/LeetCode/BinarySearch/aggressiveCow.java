package BinarySearch;
import java.util.*;
public class aggressiveCow {
    static boolean canwetake(int []nums ,int num,int k){
        int cow=1;
        int lcow=nums[0];
        for(int i=1;i<nums.length;i++){
            if((nums[i]-lcow)>=num){
                cow++;
                lcow=nums[i];
            }
            if(cow>=k){
                return true;
            }
        }
        return false;
    }
    static int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);
        int high=nums[nums.length-1]-nums[0];
        int low=1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canwetake(nums,mid,k)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }

    public static void main(String[] args) {
        int []nums = {0, 3, 4, 7, 10, 9};
        int  k = 4;
        System.out.println(aggressiveCows(nums, k));
    }
}

