package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Q28432 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] input = new String[n];
        int idx = 0;
        Set<String> inputSet = new HashSet<>();

        for (int i = 0; i < n; i++) {
            input[i] = br.readLine();

            if (input[i].equals("?")) {
                idx = i;
            }

            inputSet.add(input[i]);
        }

        int m = Integer.parseInt(br.readLine());
        String result = "";

        for (int i = 0; i < m; i++) {
            String s = br.readLine();

            if (inputSet.contains(s)) continue;

            if (idx > 0) {
                String prev = input[idx - 1];
                char start = prev.charAt(prev.length() - 1);
                if (s.charAt(0) != start) continue;
            }

            if (idx < n - 1) {
                char end = input[idx + 1].charAt(0);
                if (s.charAt(s.length() - 1) != end) continue;
            }

            result = s;
            break;
        }

        System.out.println(result);
    }
}
