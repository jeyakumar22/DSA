package DSASheet.graph;

import java.util.LinkedList;
import java.util.Queue;

class Pair{
    int i;
    int j;
    Pair(int i,int j){
        this.i =i;
        this.j =j;
    }
}
public class NoOfIslands {
    public static void main(String[] args) {
        char[][] grid = {
                {'L','L','W','W','L'},
                {'W','W','L','W','W'},
                {'L','L','W','L','W'},
                {'L','W','W','W','W'},
                {'L','W','L','W','L'}
        };
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int c=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]=='L'){
                    c++;
                    breadthSearch(i,j,n,m,visited,grid);
                }
            }
        }
        System.out.println(c);

    }

    private static void breadthSearch(int i, int j, int n, int m, boolean[][] visited,char[][] grid) {

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(i,j));
        visited[i][j] = true;

        while(!q.isEmpty()){
            Pair  p = q.poll();
            int r = p.i;
            int c = p.j;
            for(int row=-1;row<=1;row++){
                for(int col=-1;col<=1;col++){
                    if(row == 0 && col == 0) continue;
                    int nrow = r+row;
                    int ncol = c+col;

                    if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && !visited[nrow][ncol] && grid[nrow][ncol]=='L'){
                        visited[nrow][ncol] = true;
                        q.offer(new Pair(nrow,ncol));
                    }
                }
            }
        }

    }
}
