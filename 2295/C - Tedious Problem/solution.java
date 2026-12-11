import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();
 
            long[] a = new long[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
 
            StringBuilder ans = new StringBuilder();
 
            long prev = 0;
            boolean possible = true;
 
            for (int i = 0; i < n; i++) {
 
                long best = Long.MAX_VALUE;
                char operation = '?';
 
                // Option 1: No operation
                if (a[i] >= prev && a[i] < best) {
                    best = a[i];
                    operation = '-';
                }
 
                // Option 2: Addition
                long add = a[i] + x;
 
                if (add >= prev && add < best) {
                    best = add;
                    operation = '+';
                }
 
                // Option 3: Multiplication
                long mul = a[i] * x;
 
                if (mul >= prev && mul < best) {
                    best = mul;
                    operation = '*';
                }
 
                if (operation == '?') {
                    possible = false;
                    break;
                }
 
                ans.append(operation);
                prev = best;
            }
 
            if (possible) {
                System.out.println(ans);
            } else {
                System.out.println(-1);
            }
        }
 
        sc.close();
    }
}