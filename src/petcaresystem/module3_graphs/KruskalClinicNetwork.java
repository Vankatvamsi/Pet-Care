package petcaresystem.module3_graphs;

import java.util.*;

class Edge implements Comparable<Edge> {

    int src, dest, weight;

    Edge(int s, int d, int w) {

        src = s;
        dest = d;
        weight = w;
    }

    public int compareTo(Edge e) {
        return this.weight - e.weight;
    }
}

public class KruskalClinicNetwork {

    static int[] parent;

    static int find(int x) {

        if (parent[x] == x)
            return x;

        return parent[x] = find(parent[x]);
    }

    static void union(int a, int b) {

        parent[find(a)] =
                find(b);
    }

    public void buildReferralNetwork() {

        Edge[] edges = {

                new Edge(0,1,10),
                new Edge(0,2,6),
                new Edge(0,3,5),
                new Edge(1,3,15),
                new Edge(2,3,4)
        };

        Arrays.sort(edges);

        parent = new int[4];

        for (int i = 0; i < 4; i++)
            parent[i] = i;

        int cost = 0;

        System.out.println("MST Edges:");

        for (Edge e : edges) {

            if (find(e.src)
                    != find(e.dest)) {

                union(e.src,
                        e.dest);

                cost += e.weight;

                System.out.println(
                        e.src + " - " +
                        e.dest + " : " +
                        e.weight);
            }
        }

        System.out.println(
                "Total Cost = " + cost);
    }
}