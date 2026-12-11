import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
 
            int[] pos = new int[n + 1];
 
            for (int i = 0; i < n; i++) {
                int p = sc.nextInt();
                pos[p] = i;
            }
 
            long ans = 0;
            int current = 0;
 
            for (int i = n; i >= 1; i--) {
 
                int next = pos[i];
 
                ans += Math.abs(current - next);
 
                current = next;
            }
 
            System.out.println(ans);
        }
 
        sc.close();
    }
}