package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q11292 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        while (true) {
            int n = Integer.parseInt(br.readLine());

            if (n == 0) {
                break;
            }

            String[] name = new String[n];
            Double[] height = new Double[n];

            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                name[i] = st.nextToken();
                height[i] = Double.parseDouble(st.nextToken());

            }

            double max = height[0];

            for (int i = 1; i < n; i++) {
                if (height[i] > max) {
                    max = height[i];
                }
            }

            for (int i = 0; i < n; i++) {
                if (height[i] == max) {
                    System.out.print(name[i] + " ");
                }
            }

            System.out.println();
        }
    }
}
