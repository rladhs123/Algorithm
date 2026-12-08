package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Q3190 {

    static int[][] map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int k = Integer.parseInt(br.readLine());
        map = new int[n][n];
        StringTokenizer st;

        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            int row = Integer.parseInt(st.nextToken());
            int column = Integer.parseInt(st.nextToken());
            map[row - 1][column - 1] = -1;
        }

        int l = Integer.parseInt(br.readLine());
        Map<Integer, String> turns = new HashMap<>();

        for (int i = 0; i < l; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            String c = st.nextToken();
            turns.put(x, c);
        }

        int time = 0;
        boolean isEnd = true;
        int[] dy = {0, -1, 0, 1};
        int[] dx = {1, 0, -1, 0};
        int index = 0;
        int headRow = 0; int headColumn = 0;
        int tailRow = 0; int tailColumn = 0;
        boolean[][] visited = new boolean[n][n];
        visited[0][0] = true;

        while (isEnd) {
            // snake head 방향 파악
            if (turns.containsKey(time)) {
                String commend = turns.get(time);

                if (commend.equals("L")) {
                    index = (index + 1) % 4;
                } else {
                    index = (index + 3) % 4;
                }
            }
            // 그 방향으로 이동
            int nY = headRow + dy[index];
            int nX = headColumn + dx[index];
            // 1. 벽이나 몸이면 겜 끝
            if (nY < 0 || nX < 0 || nY >= n || nX >= n) {
                time++;
                break;
            }

            if (visited[nY][nX]) {
                time++;
                break;
            }

            map[headRow][headColumn] = index;
            headRow = nY; headColumn = nX;

            // 2. 안전하면 이동
            visited[headRow][headColumn] = true;
            // 3. 이동한 칸이 사과가 아니면 꼬리도 이동
            if (map[headRow][headColumn] != -1) {
                visited[tailRow][tailColumn] = false;
                int nTailY = tailRow + dy[map[tailRow][tailColumn]];
                int nTailX = tailColumn + dx[map[tailRow][tailColumn]];
                tailRow = nTailY;
                tailColumn = nTailX;
            }
            // 한턴 끝나면 시간++
            time++;
        }

        System.out.println(time);
    }
}
