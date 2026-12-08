public class MountainPeek {
    static int[] nextHigherPeak(int[] heights) {

        for(int i=0;i<heights.length;i++){
            if(i==heights.length-1){
                heights[i]=-1;
                continue;
            }
            int ans=-1;
            for(int j=i+1;j<heights.length;j++){
                if(heights[i]<heights[j]){
                    ans=heights[j];
                    break;
                }

            }
            heights[i]=ans;

        }
        return heights;
    }

    public static void main(String[] args) {
        int []heights={4 ,7, 3, 5, 2, 8, 6, 9};
        int []answer=nextHigherPeak(heights);
        for(int i=0;i<heights.length;i++){
            System.out.print(answer[i]+" ");
        }
    }
}
