package BinarySearch;
import java.util.*;

public class kthMissingPositiveInteger{
    static int findKthPositive(int[] arr, int k) {
        HashSet<Integer> n=new HashSet<>();
        int max=0;
        for(int num:arr){
            n.add(num);
            max=Math.max(max,num);
        }
        int a=0;
        for(int i=1;i<=max+k;i++){
            if(!n.contains(i)){
                a++;
            }
            if(a==k){
                return i;
            }

        }
        return 0;
    }
    static int findKthPositive1(int[] arr, int k) {

        for (int j : arr) {
            if (j <= k) {
                k++;
            } else {
                break;
            }

        }
        return k;
    }
    static int findKthPositive2(int[] arr, int k) {
        int low=0,high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if((arr[mid]-(mid+1))<k){
                low=mid+1;
            }
            else {
                high=mid-1;
            }

        }
        return k+high+1;

    }

    public static void main(String[] args) {
        int [] arr = {2,3,4,7,11};
        int  k = 5;
        System.out.println(findKthPositive(arr,k));
        System.out.println(findKthPositive1(arr,k));
        System.out.println(findKthPositive2(arr,k));
    }
}
