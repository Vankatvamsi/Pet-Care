package petcaresystem.module4_shortestpath;

public class FloydWarshallConnectivity {

    final static int INF = 99999;
    final static int V = 4;

    public void displayClinicConnectivity() {

        int graph[][] = {

                {0,5,INF,10},
                {INF,0,3,INF},
                {INF,INF,0,1},
                {INF,INF,INF,0}
        };

        int dist[][] =
                new int[V][V];

        for(int i=0;i<V;i++) {

            for(int j=0;j<V;j++) {

                dist[i][j]=graph[i][j];
            }
        }

        for(int k=0;k<V;k++) {

            for(int i=0;i<V;i++) {

                for(int j=0;j<V;j++) {

                    if(dist[i][k]+dist[k][j]
                            < dist[i][j]) {

                        dist[i][j] =
                                dist[i][k]
                                + dist[k][j];
                    }
                }
            }
        }

        System.out.println(
                "Shortest Path Matrix");

        for(int i=0;i<V;i++) {

            for(int j=0;j<V;j++) {

                if(dist[i][j]==INF)
                    System.out.print("INF ");
                else
                    System.out.print(
                            dist[i][j]+" ");
            }

            System.out.println();
        }
    }
}