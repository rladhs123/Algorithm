package graph.bfs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Q9019 {

    static int A, B;

    static class Node {
        int n;

        public Node(int n) {
            this.n = n;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());

            String ans = bfs();

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
    }

    static String bfs() {
        Queue<Node> queue = new ArrayDeque<>();
        int[] parent = new int[10000];
        char[] way = new char[10000];
        boolean[] visited = new boolean[10000];
        char[] commend = {'D', 'S', 'L', 'R'};

        queue.offer(new Node(A));
        visited[A] = true;

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            int x = curr.n;

            if (x == B) {
                break;
            }

            int[] next = {
                    (x * 2) % 10000, // D
                    x == 0 ? 9999 : x - 1, // S
                    (x % 1000) * 10 + (x / 1000), // L
                    (x % 10) * 1000 + (x / 10) // R
            };

            for (int i = 0; i < 4; i++) {
                if (visited[next[i]]) continue;

                parent[next[i]] = x;
                way[next[i]] = commend[i];
                visited[next[i]] = true;
                queue.offer(new Node(next[i]));
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = B; i != A;) {
            sb.append(way[i]);
            i = parent[i];
        }

        return sb.reverse().toString();
    }
}
