// Problem: STRONGPWD
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/START267B/problems/STRONGPWD
// Solved on: 2026-12-02T14:47:05.821Z


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int ans = 0;
            int i = 0;

            while (i < n - 2) {
                if (s.charAt(i) == s.charAt(i + 1) &&
                    s.charAt(i + 1) == s.charAt(i + 2)) {

                    ans++;
                    i += 3;
                } else {
                    i++;
                }
            }

            System.out.println(ans);
        }
    }
}
