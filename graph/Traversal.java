package DSASheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;


public class Traversal {
    public static void main(String[] args) {
    ArrayList<ArrayList<Integer>> adj= new ArrayList<>();
    for(int i=0;i<4;i++){
        adj.add(new ArrayList<>());
    }
    adj.get(0).add(1);
    adj.get(1).add(0);
    adj.get(1).add(2);
    adj.get(2).add(1);
    adj.get(0).add(3);
    adj.get(3).add(0);
        System.out.println(adj);
    int[] visited = new int[4];
    int st=3;
    //bfs(st,visited,adj);
    dfs(st,visited,adj);
    }

    public static void bfs(int st, int[] visited, ArrayList<ArrayList<Integer>> adj) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(st);
        visited[st]=1;
        while(!q.isEmpty()){
            int node = q.poll();
            System.out.println(node);
            for(Integer i:adj.get(node)){
                if(visited[i]==0){
                    //System.out.println(i);
                    visited[i]=1;
                    q.offer(i);
                }
            }
        }
    }

    public static void dfs(int st, int[] visited, ArrayList<ArrayList<Integer>> adj) {
        System.out.println(st);
        visited[st] =1;
        for(Integer i:adj.get(st)){
            if(visited[i]==0){
                dfs(i,visited,adj);
            }
        }
    }
}
