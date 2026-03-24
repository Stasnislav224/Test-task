import java.util.*;

class Graph {

    // Edge class stores destination and cost
    static class Edge {
        int to;
        int cost;

        Edge(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    private List<List<Edge>> graph;

    // Create graph with n vertices
    public Graph(int n) {
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
    }

    // Add edge from 'from' to 'to' with given cost
    public void addEdge(int from, int to, int cost) {
        graph.get(from).add(new Edge(to, cost));
    }

    // Find shortest path from start to end using Dijkstra
    public int dijkstra(int start, int end) {
        int n = graph.size();
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        for (int i = 0; i < n; i++) {

            int v = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (v == -1 || dist[j] < dist[v])) {
                    v = j;
                }
            }

            if (dist[v] == Integer.MAX_VALUE) break;

            visited[v] = true;

            for (Edge e : graph.get(v)) {
                if (dist[v] + e.cost < dist[e.to]) {
                    dist[e.to] = dist[v] + e.cost;
                }
            }
        }

        return dist[end];
    }
}