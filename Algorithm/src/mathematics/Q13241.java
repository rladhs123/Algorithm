package mathematics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q13241 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int x = a;
        int y = b;

        while (a % b != 0) {
            int tmp = a;
            a = b;
            b = tmp % b;
        }

        long result = (long) (x / b) * y;

        System.out.println(result);
    }
}
