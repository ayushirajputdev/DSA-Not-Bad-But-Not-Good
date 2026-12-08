package BinarySearch;

public class CalculatingNthRoot {
    static int prodpower(int num,int power){
        int prod=1;
        while(power!=0){
            prod*=num;
            power--;
        }
        return prod;
    }
    static int nthRoot(int N, int M) {
        // code here
        if(M==0){
            return 0;}
        int low=1,high=M,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(prodpower(mid,N)<=M){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }

        if(prodpower(ans,N)==M){
            return ans;
        }
        return -1;
    }

    public static void main(String[] args) {
        int nthroot=3;
        int numbertobeobtain=343;
        int ans=nthRoot(nthroot,numbertobeobtain);
        System.out.println("The number whose power is "+nthroot+"so as to get "+numbertobeobtain+" is "+ans);
    }
}
