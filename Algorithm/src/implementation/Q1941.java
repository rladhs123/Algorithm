package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Q1941 {

    static char[][] arr = new char[5][5];
    static int[] picked = new int[7];
    static int[] dy = {-1, 1, 0, 0};
    static int[] dx = {0, 0, -1, 1};
    static int result = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < 5; i++) {
            String s = br.readLine();

            for (int j = 0; j < 5; j++) {
                arr[i][j] = s.charAt(j);
            }
        }

        /*
        1. 이름이 이름인 만큼, 7명의 여학생들로 구성되어야 한다.
        2. 강한 결속력을 위해, 7명의 자리는 서로 가로나 세로로 반드시 인접해 있어야 한다.
        3. 화합과 번영을 위해, 반드시 ‘이다솜파’의 학생들로만 구성될 필요는 없다.
        4. 그러나 생존을 위해, ‘이다솜파’가 반드시 우위를 점해야 한다. 따라서 7명의 학생 중 ‘이다솜파’의 학생이 적어도 4명 이상은 반드시 포함되어 있어야 한다.
        */

        combination(0, 0, 0);

        System.out.println(result);
    }

    static void combination(int start, int count, int s) {
        if (count - s >= 4) {
            return;
        }

        if (count == 7) {
            if (isConnected()) {
                result++;
            }

            return;
        }

        for (int i = start; i < 25; i++) {
            picked[count] = i;
            combination(i + 1, count + 1, s + (arr[i / 5][i % 5] == 'S' ? 1 : 0));
        }
    }

    static class Node {
        int y, x;

        public Node(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    static boolean isConnected() {
        boolean[][] selected = new boolean[5][5];
        boolean[][] visited = new boolean[5][5];

        for (int index : picked) {
            selected[index / 5][index % 5] = true;
        }

        Queue<Node> queue = new ArrayDeque<>();
        queue.add(new Node(picked[0] / 5, picked[0] % 5));
        visited[picked[0] / 5][picked[0] % 5] = true;
        int count = 1;

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            for (int d = 0; d < 4; d++) {
                int ny = curr.y + dy[d];
                int nx = curr.x + dx[d];

                if (ny >= 0 && nx >= 0 && ny < 5 && nx < 5) {
                    if (selected[ny][nx] && !visited[ny][nx]) {
                        queue.offer(new Node(ny, nx));
                        visited[ny][nx] = true;
                        count++;
                    }
                }
            }
        }

        return count == 7;
    }
}
