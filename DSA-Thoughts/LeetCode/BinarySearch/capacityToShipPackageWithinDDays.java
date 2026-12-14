package BinarySearch;

public class capacityToShipPackageWithinDDays {
    static int shipWithinDays(int[] weights, int days) {
        int sum=0,low=0;
        for (int j : weights) {
            sum += j;
            low = Math.max(low, j);
        }
        int high=sum,ans=0;
        while(low<=high){
            int sum2=0;
            int day=0;
            int mid=low+(high-low)/2;
            for (int weight : weights) {
                if (sum2 + weight <= mid) {
                    sum2 += weight;
                } else {
                    day++;
                    sum2 = weight;
                }
            }
            if(day<days){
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
        int []weights = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;
        System.out.println(shipWithinDays(weights,days));
    }
}
