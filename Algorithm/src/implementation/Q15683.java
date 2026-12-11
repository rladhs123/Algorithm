package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Q15683 {

    static int N, M;
    static List<Camera> cameraList = new ArrayList<>();
    static int MIN = Integer.MAX_VALUE;
    // 위, 오른쪽, 아래, 왼쪽
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int[][][] directions = {
            {},
            {{0}, {1}, {2}, {3}}, // 1번 카메라 방향
            {{0, 2}, {1, 3}}, // 2번 카메라 방향 {위, 아래}, {오른쪽, 왼쪽}
            {{0, 1}, {1, 2}, {2, 3}, {3, 0}}, // 3번 카메라 방향 {위, 오른쪽}, {오른쪽, 아래}, {아래, 왼쪽}, {왼쪽, 위}
            {{1, 0, 2}, {2, 3, 1}, {3, 2, 0}, {0, 1, 3}}, // 4번 카메라 방향 {오른쪽, 위, 아래}, {아래, 왼쪽, 오른쪽}, {왼쪽, 아래, 위}, {위, 오른쪽, 왼쪽}
            {{0, 1, 2, 3}} // 5번 카메라 방향
    };

    static class Camera {
        int n, y, x;

        public Camera(int n, int y, int x) {
            this.n = n;
            this.y = y;
            this.x = x;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        int[][] arr = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < M; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());

                if (arr[i][j] != 0 && arr[i][j] != 6) {
                    cameraList.add(new Camera(arr[i][j], i, j));
                }
            }
        }

        dfs(0, arr);

        System.out.println(MIN);
    }

    static void dfs(int count, int[][] arr) {
        if (count == cameraList.size()) {
            search(arr);
            return;
        }

        Camera camera = cameraList.get(count);

        for (int[] dir : directions[camera.n]) {
            int[][] copyArr = new int[N][];

            for (int i = 0; i < N; i++) {
                copyArr[i] = arr[i].clone();
            }

            for (int d : dir) {
                monitoring(copyArr, camera.y, camera.x, d);
            }


            dfs(count + 1, copyArr);
        }
    }

    static void search(int[][] arr) {
        int x = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (arr[i][j] == 0) {
                    x++;
                }
            }
        }

        MIN = Math.min(MIN, x);
    }

    static void monitoring(int[][] arr, int y, int x, int d) {
        int ny = y + dy[d];
        int nx = x + dx[d];

        while (ny >= 0 && nx >= 0 && ny < N && nx < M && arr[ny][nx] != 6) {
            arr[ny][nx] = -1;
            ny += dy[d];
            nx += dx[d];
        }
    }
}
