package petcaresystem.module4_shortestpath;

public class DijkstraClinicRoute {

    static final int V = 5;

    int minDistance(int dist[], boolean visited[]) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {

            if (!visited[v] && dist[v] <= min) {

                min = dist[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    public void dijkstra(int graph[][], int src) {

        int dist[] = new int[V];
        boolean visited[] = new boolean[V];

        for (int i = 0; i < V; i++) {

            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minDistance(dist, visited);

            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v]
                        && graph[u][v] != 0
                        && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("\n===== Nearest Clinic Result =====");

        for (int i = 0; i < V; i++) {

            System.out.println("Distance from Clinic " + src +
                    " to Clinic " + i + " = " + dist[i]);
        }
    }

    // Method that Main.java will call
    public void findNearestClinic() {

        int graph[][] = {

                {0,10,0,30,100},
                {10,0,50,0,0},
                {0,50,0,20,10},
                {30,0,20,0,60},
                {100,0,10,60,0}
        };

        dijkstra(graph,0);
    }

}