package dp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q11054 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] dp = new int[n];

        for (int i = 1; i < n; i++) {
            dp[i] = 1;

            for (int j = i; j >= 0; j--) {
                if (arr[i] > arr[j]) {
                    dp[i] = Math.max(dp[j] + 1, dp[i]);
                }
            }
        }

        int[] dp1 = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            dp1[i] = 1;

            for (int j = i; j < n; j++) {
                if (arr[i] > arr[j]) {
                    dp1[i] = Math.max(dp1[j] + 1, dp1[i]);
                }
            }
        }

        int max = 0;

        for (int i = 0; i < n; i++) {
            int curr = dp[i] + dp1[i];

            if (curr > max) {
                max = curr;
            }
        }

        System.out.println(max - 1);
    }
}
