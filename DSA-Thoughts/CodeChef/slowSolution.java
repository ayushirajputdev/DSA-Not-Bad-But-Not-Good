import java.util.*;
import java.lang.*;
import java.io.*;

public class slowSolution
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no. of test case");
        int num=sc.nextInt();
        for(int j=0;j<num;j++){
            int maxT=sc.nextInt();
            int maxN=sc.nextInt();
            int sumN=sc.nextInt();
            int sum=0;
            int ans=0;
            for(int i=0;i<maxT;i++){
                sum+=maxN;

                if(sum<=sumN){
                    ans+=maxN*maxN;
                    continue;
                }
                else{
                    maxN=sumN-sum+maxN;
                    ans+=maxN*maxN;
                    break;
                }

            }
            System.out.println(ans);

        }

    }
}

