package DSASheet.graph;

import java.util.ArrayList;
import java.util.Arrays;

public class GraphRepresentation {
    public static void main(String[] args) {
        adjMatrix();
        adjList();
        adjMatrixWeighted();
        weightedAdjList();
    }



    //i done for undirected graph
    //for directed graph no need to do v - u...
    private static void adjMatrix() {
        int[][] adj = new int[6][6];

        //edge between 1,2
        //we can do manual
        adj[1][2] = 1;
        adj[2][1] = 1;
        adj[1][3] = 1;
        adj[3][1] = 1;
        adj[3][4] = 1;
        adj[4][3] = 1;
        adj[2][4] = 1;
        adj[4][2] = 1;
        adj[2][5] = 1;
        adj[5][2] = 1;
        adj[4][5] = 1;
        adj[5][4] = 1;

        for(int i=0;i< adj.length;i++){
            System.out.println(Arrays.toString(adj[i]));
        }

        int[][] adjList  = {{},{2,3},{1,4,5},{1,4},{2,3,5},{2,4}};
        System.out.println(Arrays.deepToString(adjList));
    }

    private static void adjList() {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i=0;i<6;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(1).add(3);
        adj.get(3).add(1);
        adj.get(3).add(4);
        adj.get(4).add(3);
        adj.get(2).add(4);
        adj.get(4).add(2);
        adj.get(2).add(5);
        adj.get(5).add(2);
        adj.get(4).add(5);
        adj.get(5).add(4);

        System.out.println(adj);
    }


    private static void adjMatrixWeighted() {
        int[][] adj = new int[6][6];

        //edge between 1,2
        //we can do manual
        adj[1][2] = 2;
        adj[2][1] = 2;
        adj[1][3] = 3;
        adj[3][1] = 3;
        adj[3][4] = 4;
        adj[4][3] = 4;
        adj[2][4] = 1;
        adj[4][2] = 1;
        adj[2][5] = 6;
        adj[5][2] = 6;
        adj[4][5] = 3;
        adj[5][4] = 3;

        for(int i=0;i< adj.length;i++){
            System.out.println(Arrays.toString(adj[i]));
        }
    }

    private static void weightedAdjList() {


        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i=0;i<6;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(new int[]{2,2});
        adj.get(2).add(new int[]{1,2});
        adj.get(1).add(new int[]{3,3});
        adj.get(3).add(new int[]{1,3});
        adj.get(3).add(new int[]{4,4});
        adj.get(4).add(new int[]{3,4});
        adj.get(2).add(new int[]{4,1});
        adj.get(4).add(new int[]{2,1});
        adj.get(2).add(new int[]{5,6});
        adj.get(5).add(new int[]{2,6});
        adj.get(4).add(new int[]{5,3});
        adj.get(5).add(new int[]{4,3});

        for (int[] edge : adj.get(1)) {
            System.out.print("(" + edge[0] + "," + edge[1] + ") ");
        }
    }
}

//weighted edge using pair class

/*static class Edge {
    int to;
    int weight;

    Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
    adj.get(u).add(new Edge(v, w));
    adj.get(v).add(new Edge(u, w)); 
}*/
