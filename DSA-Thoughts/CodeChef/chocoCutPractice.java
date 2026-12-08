import java.util.*;
        import java.lang.*;
        import java.io.*;

public class chocoCutPractice
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        for(int i=0;i<num;i++){
            int l=sc.nextInt();
            int b=sc.nextInt();
            int req=sc.nextInt();

            int ansfinal=0;
            int ansfinal2=0;


            for(int j=0;j<=l;j++){

                if(j*b>=req){
                    int ans=l*b-j*b;
                    ansfinal=Math.max(ans,ansfinal);

                }



            }
            for(int j=0;j<=b;j++){

                if(j*l>=req){
                    int ans2=l*b-j*l;
                    ansfinal2=Math.max(ans2,ansfinal2);
                }



            }
            System.out.println(Math.max(ansfinal,ansfinal2));
        }


    }
}

