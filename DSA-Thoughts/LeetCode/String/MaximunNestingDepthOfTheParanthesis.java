package String;

public class MaximunNestingDepthOfTheParanthesis {
    static int maxDepth(String s) {
        int a=0,b=0,ans=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                a++;
                ans=Math.max(a,ans);
            }
            else if(s.charAt(i)==')'){
                b++;
                if(b==0){
                    a=0;
                }
                else{
                    a--;
                }
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        String s = "(1+(2*3)+((8)/4))+1";
        System.out.println(maxDepth(s));
    }
}
