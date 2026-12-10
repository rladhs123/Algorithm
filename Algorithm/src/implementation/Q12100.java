package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Q12100 {

    static int N;
    static int MAX = -1;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N][N];
        StringTokenizer st;

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        dfs(0, arr);

        System.out.println(MAX);
    }

    static void dfs(int count, int[][] currArray) {
        if (count == 5) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (currArray[i][j] > MAX) {
                        MAX = currArray[i][j];
                    }
                }
            }

            return;
        }

        // 4방향으로 쭉 밀기 (위, 아래, 왼쪽, 오른쪽)
        for (int i = 0; i < 4; i++) {
            dfs(count + 1, move(currArray, i));
        }
    }

    static int[][] move(int[][] array, int dir) {
        int[][] result = new int[N][N];

        for (int i = 0; i < N; i++) {
            int[] line = new int[N];

            // dir = 0 (왼쪽), 1 (오른쪽), 2 (위쪽), 3 (아래쪽)
            if (dir == 0) {
                for (int j = 0; j < N; j++) {
                    line[j] = array[i][j];
                }

                int[] m = merge(line);

                for (int j = 0; j < N; j++) {
                    result[i][j] = m[j];
                }
            } else if (dir == 1) {
                for (int j = 0; j < N; j++) {
                    line[j] = array[i][N - j - 1];
                }

                int[] m = merge(line);

                for (int j = 0; j < N; j++) {
                    result[i][N - j - 1] = m[j];
                }
            } else if (dir == 2) {
                for (int j = 0; j < N; j++) {
                    line[j] = array[j][i];
                }

                int[] m = merge(line);

                for (int j = 0; j < N; j++) {
                    result[j][i] = m[j];
                }
            } else {
                for (int j = 0; j < N; j++) {
                    line[j] = array[N - j - 1][i];
                }

                int[] m = merge(line);

                for (int j = 0; j < N; j++) {
                    result[N - j - 1][i] = m[j];
                }
            }
        }

        return result;
    }

    static int[] merge(int[] line) {
        int[] a = new int[N];
        int index = 0;

        for (int i = 0; i < N; i++) {
            if (line[i] != 0) {
                a[index] = line[i];
                index++;
            }
        }

        for (int i = 0; i < N - 1; i++) {
            if (a[i] == a[i + 1]) {
                a[i] *= 2;
                a[i + 1] = 0;
            }
        }

        int[] result = new int[N];
        index = 0;

        for (int i = 0; i < N; i++) {
            if (a[i] != 0) {
                result[index] = a[i];
                index++;
            }
        }

        return result;
    }
}
