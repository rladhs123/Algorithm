package graph.bfs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Q2638 {

    static int[][] arr;
    static int N, M;
    static int[] dy = {-1, 1, 0, 0};
    static int[] dx = {0, 0, -1, 1};

    static class Node {
        int y, x;

        public Node(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        arr = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < M; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        boolean check = true;
        int time = 0;

        while (check) {
            if (!findCheese()) {
                break;
            }

            // 먼저 치즈가 아닌 공간 탐색 (0,0)은 항상 치즈가 아니기 때문에 저 좌표넣고 bfs
            searchEmptySpace();

            // 치즈 부분들 탐색해서 두 변 이상 외부 공기와 닿은 치즈들 마킹
            boolean[][] target = new boolean[N][M];

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (arr[i][j] == 1) {
                        int count = 0;

                        for (int k = 0; k < 4; k++) {
                            int ny = i + dy[k];
                            int nx = j + dx[k];

                            if (ny < 0 || nx < 0 || ny >= N || nx >= M) {
                                continue;
                            }

                            if (arr[ny][nx] == -1) {
                                count++;
                            }
                        }

                        if (count >= 2) {
                            target[i][j] = true;
                        }
                    }
                }
            }

            // 마킹해놓은 치즈들 -1로 변경
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (target[i][j]) {
                        arr[i][j] = -1;
                    }
                }
            }

            time++;
        }

        System.out.println(time);
    }

    static boolean findCheese() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (arr[i][j] == 1) {
                    return true;
                }
            }
        }

        return false;
    }

    static void searchEmptySpace() {
        Queue<Node> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[N][M];
        queue.offer(new Node(0, 0));
        visited[0][0] = true;
        arr[0][0]= -1;

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            for (int i = 0; i < 4; i++) {
                int ny = curr.y + dy[i];
                int nx = curr.x + dx[i];

                if (ny < 0 || nx < 0 || ny >= N || nx >= M) {
                    continue;
                }

                if (arr[ny][nx] == 1 || visited[ny][nx]) {
                    continue;
                }

                queue.add(new Node(ny, nx));
                visited[ny][nx] = true;
                arr[ny][nx] = -1;
            }
        }
    }
}
