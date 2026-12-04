package mathematics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q22940 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        double[][] arr = new double[n][n + 1];
        StringTokenizer st;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < n + 1; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < n - 1; i++) {
            int p = i;

            for (int r = i + 1; r < n; r++) {
                if (Math.abs(arr[r][i]) > Math.abs(arr[p][i])) {
                    p = r;
                }
            }

            double[] tmp = arr[i];
            arr[i] = arr[p];
            arr[p] = tmp;

            for (int j = i + 1; j < n; j++) {
                double m = arr[j][i] / arr[i][i];

                for (int k = 0; k < n + 1; k++) {
                    arr[j][k] = arr[j][k] - m * arr[i][k];
                }

            }
        }

        double[] result = new double[n];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= i; j--) {
                arr[i][n] -= arr[i][j] * result[j];
            }

            result[i] = arr[i][n] / arr[i][i];
        }

        for (double i : result) {
            System.out.print(Math.round(i) + " ");
        }
    }
}
