package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Q2331 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int p = Integer.parseInt(st.nextToken());
        Set<Integer> set = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        set.add(a);
        list.add(a);
        int curr = 0;
        int prev = a;

        while (true) {
            String s = Integer.toString(prev);

            for (int i = 0; i < s.length(); i++) {
                curr += (int) Math.pow((s.charAt(i) - '0'), p);
            }

            if (set.contains(curr)) {
                break;
            }

            set.add(curr);
            list.add(curr);
            prev = curr;
            curr = 0;
        }

        int result = 0;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == curr) {
                break;
            }

            result++;
        }

        System.out.println(result);
    }
}
