package graph.bfs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Q16946 {

    static int N, M;
    static int[][] map;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};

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
        map = new int[N][M];

        for (int i = 0; i < N; i++) {
            String s = br.readLine();

            for (int j = 0; j < M; j++) {
                map[i][j] = s.charAt(j) - '0';
            }
        }

        List<Integer> areaList = new ArrayList<>();
        areaList.add(0);
        areaList.add(0);
        int id = 2;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 0) {
                    areaList.add(bfs(i, j, id));
                    id++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] != 1) {
                    sb.append(0);
                    continue;
                }

                Set<Integer> set = new HashSet<>();

                for (int k = 0; k < 4; k++) {
                    int ny = i + dy[k];
                    int nx = j + dx[k];

                    if (ny < 0 || nx < 0 || ny >= N || nx >= M) continue;
                    if (map[ny][nx] == 1) continue;

                    set.add(map[ny][nx]);
                }

                int result = 1;

                for (Integer x : set) {
                    result += areaList.get(x);
                }

                sb.append(result % 10);
            }

            sb.append('\n');
        }

        System.out.print(sb);
    }

    static int bfs(int y, int x, int id) {
        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(new Node(y, x));
        map[y][x] = id;
        int count = 1;

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            for (int i = 0; i < 4; i++) {
                int ny = curr.y + dy[i];
                int nx = curr.x + dx[i];

                if (ny < 0 || nx < 0 || ny >= N || nx >= M) continue;
                if (map[ny][nx] != 0) continue;

                queue.offer(new Node(ny, nx));
                map[ny][nx] = id;
                count++;
            }
        }

        return count;
    }
}
