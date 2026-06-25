package petcaresystem.module4_shortestpath;

import java.util.*;

public class TopologicalTreatmentSchedule {

    static int V = 6;

    static void addEdge(
            ArrayList<ArrayList<Integer>> graph,
            int u,
            int v) {

        graph.get(u).add(v);
    }

    static void topologicalSortUtil(
            int v,
            boolean[] visited,
            Stack<Integer> stack,
            ArrayList<ArrayList<Integer>> graph) {

        visited[v] = true;

        for(int n : graph.get(v)) {

            if(!visited[n]) {

                topologicalSortUtil(
                        n,
                        visited,
                        stack,
                        graph);
            }
        }

        stack.push(v);
    }

    public static void generateTreatmentSchedule() {

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for(int i=0;i<V;i++)
            graph.add(new ArrayList<>());

        addEdge(graph,5,2);
        addEdge(graph,5,0);
        addEdge(graph,4,0);
        addEdge(graph,4,1);
        addEdge(graph,2,3);
        addEdge(graph,3,1);

        Stack<Integer> stack =
                new Stack<>();

        boolean visited[] =
                new boolean[V];

        for(int i=0;i<V;i++) {

            if(!visited[i]) {

                topologicalSortUtil(
                        i,
                        visited,
                        stack,
                        graph);
            }
        }

        System.out.println(
                "Treatment Schedule Order");

        while(!stack.empty()) {

            System.out.print(
                    stack.pop() + " ");
        }
    }
}