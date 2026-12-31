package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Q1065 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int ans = n >= 100 ? 99 : n;

        for (int i = 100; i <= n; i++) {
            int x = (i / 100) - ((i / 10) % 10);
            int y = ((i / 10) % 10) - (i % 10);

            if (x == y) {
                ans++;
            }
        }

        System.out.println(ans);
    }
}
