package graph.dijkstra;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Q23801 {

    static int N, M;
    static int X, Z;
    static int P;
    static List<ArrayList<Node>> graph;
    static long INF = Long.MAX_VALUE;

    static class Node implements Comparable<Node> {
        int to;
        long weight;

        public Node(int to, long weight) {
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(Node o) {
            return Long.compare(this.weight, o.weight);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            graph.get(u).add(new Node(v, w));
            graph.get(v).add(new Node(u, w));
        }

        st = new StringTokenizer(br.readLine());
        X = Integer.parseInt(st.nextToken());
        Z = Integer.parseInt(st.nextToken());
        P = Integer.parseInt(br.readLine());

        long[] distX = dijkstra(X);
        long[] distZ = dijkstra(Z);

        long answer = INF;
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < P; i++) {
            int y = Integer.parseInt(st.nextToken());
            if (distX[y] == INF || distZ[y] == INF) continue;
            answer = Math.min(answer, distX[y] + distZ[y]);
        }

        System.out.println(answer == INF ? -1 : answer);
    }

    static long[] dijkstra(int start) {
        PriorityQueue<Node> queue = new PriorityQueue<>();
        long[] dist = new long[N + 1];
        Arrays.fill(dist, INF);
        dist[start] = 0;
        queue.offer(new Node(start, 0));

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (dist[curr.to] < curr.weight) continue;

            for (Node next : graph.get(curr.to)) {
                long nd = dist[curr.to] + next.weight;
                if (nd < dist[next.to]) {
                    dist[next.to] = nd;
                    queue.offer(new Node(next.to, nd));
                }
            }
        }

        return dist;
    }
}

