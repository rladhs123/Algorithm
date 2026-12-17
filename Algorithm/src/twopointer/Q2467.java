package twopointer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q2467 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int result = Integer.MAX_VALUE;
        int[] index = new int[2];
        int right = n - 1;
        int left = 0;

        while (left != right && result != 0) {
            if (Math.abs(arr[left] + arr[right]) < Math.abs(result)) {
                result = arr[left] + arr[right];
                index[0] = left;
                index[1] = right;
            }

            if (Math.abs(arr[left]) > Math.abs(arr[right])) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(arr[index[0]] + " " + arr[index[1]]);
    }
}
