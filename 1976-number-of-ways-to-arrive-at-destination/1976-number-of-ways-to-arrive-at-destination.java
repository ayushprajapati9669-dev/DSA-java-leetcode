
import java.util.*;

class Solution {

    static final int MOD = 1000000007;

    static class Edge {
        int src, dst;
        long wt;

        public Edge(int s, int d, long wt) {
            this.src = s;
            this.dst = d;
            this.wt = wt;
        }
    }

    static class Pair implements Comparable<Pair> {
        int node;
        long path;

        public Pair(int n, long p) {
            this.node = n;
            this.path = p;
        }

        @Override
        public int compareTo(Pair p) {
            return Long.compare(this.path, p.path);
        }
    }

    public ArrayList<Edge>[] createGraph(int n, int[][] roads) {

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < roads.length; i++) {

            int u = roads[i][0];
            int v = roads[i][1];
            long wt = roads[i][2];

            graph[u].add(new Edge(u, v, wt));
            graph[v].add(new Edge(v, u, wt));
        }

        return graph;
    }

    public int dijkstra(int n, ArrayList<Edge>[] graph) {

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        long[] dis = new long[n];
        long[] ways = new long[n];

        Arrays.fill(dis, Long.MAX_VALUE);

        dis[0] = 0;
        ways[0] = 1;

        pq.add(new Pair(0, 0));

        while (!pq.isEmpty()) {

            Pair pr = pq.remove();

            int u = pr.node;

            if (pr.path > dis[u]) continue;

            for (Edge e : graph[u]) {

                int v = e.dst;
                long wt = e.wt;

                long newDistance = dis[u] + wt;

                if (newDistance < dis[v]) {

                    dis[v] = newDistance;
                    ways[v] = ways[u];

                    pq.add(new Pair(v, dis[v]));

                } 
                else if (newDistance == dis[v]) {

                    ways[v] = (ways[u] + ways[v]) % MOD;
                }
            }
        }

        return (int) ways[n - 1];
    }

    public int countPaths(int n, int[][] roads) {

        ArrayList<Edge>[] graph = createGraph(n, roads);

        return dijkstra(n, graph);
    }
}
