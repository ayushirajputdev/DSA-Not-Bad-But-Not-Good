package BinarySearch;

public class FindSqrt {
    static int mySqrt(int n) {
        int low=1,high=n,ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if((long)mid*mid<=n){
                low=mid+1;
                ans=mid;
            }
            else {
                high=mid-1;
            }

        }
        return ans;

    }

    public static void main(String[] args) {
        int num=171;
        int ans=mySqrt(num);
        System.out.println("the sqrt or nearest sqrt is "+ans);

    }
}
