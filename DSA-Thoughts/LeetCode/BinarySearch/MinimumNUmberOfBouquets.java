package BinarySearch;

public class MinimumNUmberOfBouquets {
    static int minDays(int[] bloomDay, int m, int k) {
        if(m*k>bloomDay.length){
            return -1;
        }
        int counter=0;
        int bou=0;
        int ans=-1;
        int max=0,min=Integer.MAX_VALUE;
        for(int i=0;i<bloomDay.length;i++){
            if(max<=bloomDay[i]){
                max=bloomDay[i];
            }
            if(min>=bloomDay[i]){
                min=bloomDay[i];
            }
        }
        while(min<=max){
            int mid=min+(max-min)/2;
            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i]<=mid){
                    counter++;
                }else{
                    counter=0;
                }
                if(counter>=k){
                    bou++;
                    counter=0;
                }

            }
            if(bou>=m){
                ans=mid;
                max=mid-1;
            }
            else{
                min=mid+1;
            }
            bou=0;
            counter=0;
        }
        return ans;

    }

    public static void main(String[] args) {
        int []bloomDay = {7,7,7,7,12,7,7};
        int m = 2, k = 3;
        int ans=minDays(bloomDay,m,k);
        System.out.println(ans);
    }
}
