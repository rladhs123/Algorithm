package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Q28445 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        TreeSet<String> colors = new TreeSet<>();

        for (int i = 0; i < 2; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            colors.add(st.nextToken());
            colors.add(st.nextToken());
        }

        StringBuilder sb = new StringBuilder();

        for (String body : colors) {
            for (String tail : colors) {
                sb.append(body).append(" ").append(tail).append('\n');
            }
        }

        System.out.print(sb);
    }
}
