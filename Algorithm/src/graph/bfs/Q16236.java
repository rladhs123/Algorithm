package graph.bfs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Q16236 {

    static int N;
    static int[][] map;
    static int[] dy = {1, 0, -1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int sharkY, sharkX;
    static int SIZE = 2; // 상어 크기
    static int FEED = 0; // 상어가 먹은 먹이 수
    static int result = 0;

    static class Node {
        int y, x;

        public Node(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        map = new int[N][N];
        StringTokenizer st;

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());

                if (map[i][j] == 9) {
                    sharkY = i;
                    sharkX = j;
                    map[i][j] = 0;
                }
            }
        }

        while (bfs()) {}

        System.out.println(result);
    }

    static boolean bfs() {
        Queue<Node> queue = new ArrayDeque<>();
        int[][] dist = new int[N][N];

        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        queue.offer(new Node(sharkY, sharkX));
        dist[sharkY][sharkX] = 0;
        int bestD = Integer.MAX_VALUE;
        int bestDy = -1;
        int bestDx = -1;

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            int d = dist[curr.y][curr.x];

            if (d > bestD) break;

            if (map[curr.y][curr.x] != 0 && map[curr.y][curr.x] < SIZE) {
                if (d < bestD || (d == bestD && curr.y < bestDy) || (d == bestD && curr.y == bestDy && curr.x < bestDx)) {
                    bestD = d;
                    bestDy = curr.y;
                    bestDx = curr.x;
                }
            }

            for (int i = 0; i < 4; i++) {
                int ny = curr.y + dy[i];
                int nx = curr.x + dx[i];

                if (ny < 0 || nx < 0 || ny >= N || nx >= N) continue;
                if (dist[ny][nx] != -1) continue;
                if (map[ny][nx] > SIZE) continue;


                queue.offer(new Node(ny, nx));
                dist[ny][nx] = d + 1;
            }
        }

        if (bestDy == -1) {
            return false;
        }

        FEED++;
        if (FEED == SIZE) {
            SIZE++;
            FEED = 0;
        }
        map[bestDy][bestDx] = 0;
        sharkY = bestDy;
        sharkX = bestDx;
        result += bestD;
        return true;
    }
}
