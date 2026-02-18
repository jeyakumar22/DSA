package DSASheet.graph;

import java.util.ArrayList;
import java.util.Arrays;

public class NoOfProvices {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        //5 nodes
        // 0->1 , 0->2
        // 3->4
        //5

        for(int i=0;i<=5;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(0).add(2);
        adj.get(2).add(0);
        adj.get(3).add(4);
        adj.get(4).add(3);
        int[] visited = new int[6];

        int c=0;
        for(int i=0;i<=5;i++){
            if(visited[i]==0){
                c++;
                Traversal.bfs(i,visited,adj);
            }
        }
        System.out.println(c);
    }
}
