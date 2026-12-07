package hashing;
import java.util.*;
public class SingleElementInSortedArray {
    static int singleNonDuplicate(int[] nums) {
        HashMap<Integer,Integer> num=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            num.put(nums[i],num.getOrDefault(nums[i],0)+1);
        }
        int ans=0;
        for(int n:num.keySet()){
            if(num.get(n)==1){
                ans=n;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int []nums={1,1,2,3,3,4,4,8,8};
        int ans=singleNonDuplicate(nums);

            System.out.println("the number with single occurence is "+ans);

    }
}
