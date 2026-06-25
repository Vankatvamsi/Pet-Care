package petcaresystem.module3_graphs;

import java.util.*;

public class DFSTreatmentNetwork {

    static void dfs(ArrayList<ArrayList<Integer>> graph,
                    int node,
                    boolean[] visited) {

        visited[node] = true;

        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {

                dfs(graph,
                        neighbor,
                        visited);
            }
        }
    }

    public void displayTreatmentNetwork() {

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < 5; i++)
            graph.add(new ArrayList<>());

        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(2).add(4);

        boolean[] visited =
                new boolean[5];

        System.out.println("DFS Traversal:");

        dfs(graph, 0, visited);
    }
}