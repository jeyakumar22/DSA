package DSASheet.graph;

import java.util.LinkedList;
import java.util.Queue;

class Oran {
    int r;
    int c;
    int t;

    public Oran(int r, int c, int t) {
        this.r = r;
        this.c = c;
        this.t = t;
    }
}
public class RottenOranges {
    public static void main(String[] args) {
        int[][] orange = {
                {2,1,0},
                {1,1,0},
                {2,1,0}
        };
        int n= orange.length;
        int m=orange[0].length;
        int[][] visited = new int[n][m];
        Queue<Oran> q = new LinkedList<>();
        int fresh =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(orange[i][j]==2){
                    q.offer(new Oran(i,j,0));
                    visited[i][j] = 2;
                }
                if(orange[i][j]==1){
                    fresh++;
                }
            }
        }
        int time =0;
        int cnt =0;
        while(!q.isEmpty()){
            Oran o = q.poll();

            int r=o.r;
            int c=o.c;
            int t=o.t;
            if(t>time) time =t;
            int[] dr = {-1,0,1,0};
            int[] dc = {0,1,0,-1};

            for(int i=0;i<4;i++){
                int row = r+dr[i];
                int col = c+dc[i];

                if(row>=0 && row<n && col>=0 && col<m && orange[row][col]==1 && visited[row][col]==0){
                    cnt++;
                    visited[row][col] = 2;
                    q.offer(new Oran(row,col,t+1));
                }
            }
        }

        if(cnt != fresh) System.out.println(-1);
        else{
            System.out.println(time);
        }

    }
}
