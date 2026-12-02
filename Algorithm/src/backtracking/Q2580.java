package backtracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Q2580 {

    static int[][] table = new int[9][9];
    static List<Node> emptyList = new ArrayList<>();

    static class Node {
        int row, column;

        public Node(int row, int column) {
            this.row = row;
            this.column = column;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        for (int i = 0; i < 9; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < 9; j++) {
                table[i][j] = Integer.parseInt(st.nextToken());

                if (table[i][j] == 0) {
                    emptyList.add(new Node(i, j));
                }
            }
        }

        dfs(0);

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(table[i][j] + " ");
            }

            if (i == 8) break;

            System.out.println();
        }
    }

    static boolean dfs(int index) {
        if (index == emptyList.size()) {
            return true;
        }

        Node curr = emptyList.get(index);
        boolean[] nums = new boolean[10];

        // row, column 사용된 숫자들 체크
        for (int i = 0; i < 9; i++) {
            nums[table[curr.row][i]] = true;
            nums[table[i][curr.column]] = true;
        }

        // 현재 빈 칸이 속한 정사각형에 사용된 숫자들 체크
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                nums[table[(curr.row / 3) * 3 + i][(curr.column / 3) * 3 + j]] = true;
            }
        }

        for (int j = 1; j < 10; j++) {
            if (nums[j]) continue;

            table[curr.row][curr.column] = j;
            if (dfs(index + 1)) return true;
            table[curr.row][curr.column] = 0;
        }

        return false;
    }
}
