import java.util.*;
import java.lang.*;
import java.io.*;
public class ATMMachine {

    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of testcases");
        int num=sc.nextInt();
        for(int l=0;l<num;l++){
            System.out.println("enter the number of person");
            int n=sc.nextInt();
            System.out.println("enter the total amount present in the atm");
            int k=sc.nextInt();
            int []arr=new int[n];
            System.out.println("enter the array containing the amount for each person");
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            System.out.println("the answer is 1 if the amount is debited else 0");
            for(int i=0;i<n;i++){
                k=k-arr[i];
                if(k<0){
                    System.out.print("0");
                    k=k+arr[i];
                }
                else{
                    System.out.print("1");
                }
            }
            System.out.println();
        }

    }
}

