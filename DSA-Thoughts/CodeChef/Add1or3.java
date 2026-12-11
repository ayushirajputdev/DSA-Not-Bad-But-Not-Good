import java.util.*;
        import java.lang.*;
        import java.io.*;

public class Add1or3 {

    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            int x = sc.nextInt();
            int m = sc.nextInt();
            if (m >= x && m <= (long) 3 * x && (m - x) % 2 == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }


        }

    }

}
