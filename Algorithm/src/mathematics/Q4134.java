package mathematics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Q4134 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        for (int i = 0; i < t; i++) {
            long n = Long.parseLong(br.readLine());

            if (n < 2) {
                n = 2;
            }

            for (long j = n; ; j++) {
                boolean isPrime = true;

                for (long k = 2; k * k <= j; k++) {
                    if (j % k == 0) {
                        isPrime = false;
                        break;
                    }
                }

                if (isPrime) {
                    System.out.println(j);
                    break;
                }
            }
        }
    }
}
