package graph.bfs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Q1194 {

    static int N, M;
    static char[][] map;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};

    static class Node {
        int y, x, count, mask;

        public Node(int y, int x, int count, int mask) {
            this.y = y;
            this.x = x;
            this.count = count;
            this.mask = mask;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new char[N][M];
        int startY = 0;
        int startX = 0;

        for (int i = 0; i < N; i++) {
            String s = br.readLine();

            for (int j = 0; j < M; j++) {
                map[i][j] = s.charAt(j);

                if (map[i][j] == '0') {
                    startY = i;
                    startX = j;
                }
            }
        }

        int result = bfs(startY, startX);

        System.out.println(result);
    }

    static int bfs(int startY, int startX) {
        Queue<Node> queue = new ArrayDeque<>();
        boolean[][][] visited = new boolean[N][M][64];
        queue.offer(new Node(startY, startX, 0, 0));
        visited[startY][startX][0] = true;

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (map[curr.y][curr.x] == '1') {
                return curr.count;
            }

            for (int i = 0; i < 4; i++) {
                int ny = curr.y + dy[i];
                int nx = curr.x + dx[i];

                // 다음 좌표가 범위 map 바깥
                if (ny < 0 || nx < 0 || ny >= N || nx >= M) continue;
                // 다음 좌표가 벽
                if (map[ny][nx] == '#') continue;
                // 다음 좌표가 문인데 열쇠가 없는 경우
                if ((map[ny][nx] >= 'A' && map[ny][nx] <= 'F') && (curr.mask & (1 << (map[ny][nx] - 'A'))) == 0) continue;
                // 다음 좌표가 열쇠
                int nmask = curr.mask;
                if (map[ny][nx] >= 'a' && map[ny][nx] <= 'f') {
                    nmask = (curr.mask | 1 << (map[ny][nx] - 'a'));
                }
                // 같은 상태로 방문했던 곳을 방문한 경우
                if (visited[ny][nx][nmask]) continue;

                queue.offer(new Node(ny, nx, curr.count + 1, nmask));
                visited[ny][nx][nmask] = true;
            }
        }

        return -1;
    }
}
