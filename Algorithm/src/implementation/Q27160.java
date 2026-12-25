package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q27160 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int s = 0;
        int b = 0;
        int l = 0;
        int p = 0;

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String fruit = st.nextToken();
            int count = Integer.parseInt(st.nextToken());

            if (fruit.equals("STRAWBERRY")) {
                s += count;
            } else if (fruit.equals("BANANA")) {
                b += count;
            } else if (fruit.equals("LIME")) {
                l += count;
            } else {
                p += count;
            }
        }

        if (s == 5 || b == 5 || l == 5 || p == 5) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
