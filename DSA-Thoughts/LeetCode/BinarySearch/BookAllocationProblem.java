package BinarySearch;

public class BookAllocationProblem {
        static int fun(int [] nums,int pages){
            int st=1,pag=0;
            for (int num : nums) {
                if ((pag + num) <= pages) {
                    pag += num;
                } else {
                    pag = num;
                    st++;
                }
            }
            return st;
        }
        static int findPages(int[] nums, int k) {
            if(nums.length<k){
                return -1;
            }
            int max=0,sum=0;
            for (int num : nums) {
                max = Math.max(max, num);
                sum += num;
            }
            int low=max,high=sum;
            while(low<=high){
                int pages=low+(high-low)/2;
                int student=fun(nums,pages);
                if(student>k){
                    low=pages+1;
                }
                else{
                    high=pages-1;
                }
            }
            return low;

        }

    public static void main(String[] args) {

            int [] nums = {12, 34, 67, 90};
        int m=2;
        System.out.println("the answer is "+findPages(nums,m));
    }

    }
