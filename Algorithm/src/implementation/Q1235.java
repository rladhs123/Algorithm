package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Q1235 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String [] arr = new String[n];

        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }

        Set<String> set = new HashSet<>();
        int result = 1;
        int index = arr[0].length() - 1;

        while (true) {
            boolean b = true;

            for (String s : arr) {
                if (set.contains(s.substring(index))) {
                    b = false;
                    result++;
                    index--;
                    break;
                }

                set.add(s.substring(index));
            }

            if (b) {
                break;
            }
        }

        System.out.println(result);
    }
}
