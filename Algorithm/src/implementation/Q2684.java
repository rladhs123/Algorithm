package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Q2684 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int p = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < p; i++) {
            String s = br.readLine();
            int ttt = 0; int tth = 0; int tht = 0; int thh = 0;
            int htt = 0; int hth = 0; int hht = 0; int hhh = 0;

            for (int j = 1; j < s.length() - 1; j++) {
                char c = s.charAt(j);
                char prev = s.charAt(j - 1);
                char next = s.charAt(j + 1);

                if (c == 'T') {
                    if (prev == 'T') {
                        if (next == 'T') {
                            ttt++;
                        } else {
                            tth++;
                        }
                    } else {
                        if (next == 'T') {
                            htt++;
                        } else {
                            hth++;
                        }
                    }
                } else {
                    if (prev == 'T') {
                        if (next == 'T') {
                            tht++;
                        } else {
                            thh++;
                        }
                    } else {
                        if (next == 'T') {
                            hht++;
                        } else {
                            hhh++;
                        }
                    }
                }
            }

            sb.append(ttt).append(" ").append(tth).append(" ").append(tht).append(" ").append(thh).append(" ")
                    .append(htt).append(" ").append(hth).append(" ").append(hht).append(" ").append(hhh).append('\n');
        }

        System.out.print(sb);
    }
}
