package petcaresystem.module3_graphs;

import java.util.*;

public class BFSNearestClinic {

    static void bfs(ArrayList<ArrayList<Integer>> graph,
                    int start) {

        boolean[] visited =
                new boolean[graph.size()];

        Queue<Integer> q =
                new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(node + " ");

            for (int neighbor : graph.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
    }

    public void findConnectedClinics() {

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < 5; i++)
            graph.add(new ArrayList<>());

        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(2).add(4);

        System.out.println("BFS Traversal:");

        bfs(graph, 0);
    }
}