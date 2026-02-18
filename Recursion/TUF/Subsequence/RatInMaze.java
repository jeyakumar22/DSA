package DSASheet.Recursion.TUF.Subsequence;

public class RatInMaze {
    public static void main(String[] args) {

        int[][] maze ={ {1,1,1,1},{1,1,0,1},{0,1,1,1},{0,0,0,1}};
        int row =0;
        int col=0;
        int [][] visited = new int[maze.length][maze[0].length];
        helper(maze,row,col,"",visited);


    }

    private static void helper(int[][] maze, int row, int col,String ans,int[][] visited ) {
        if(row == maze.length-1 && col == maze.length-1){
            System.out.println(ans);
            return ;
        }

        visited[row][col] =1;
        if(safe(maze,row+1,col,ans,visited)){

            helper(maze,row+1,col,ans+"D",visited);

        }if(safe(maze,row-1,col,ans,visited)){

            //System.out.println("hi" + ans + " " +row +" " +col);

            helper(maze,row-1,col,ans+"L",visited);
        }if(safe(maze,row,col+1,ans,visited)){

            //System.out.println("hi" + ans + " " +row +" " +col);
            helper(maze,row,col+1,ans+"R",visited);

        }if(safe(maze,row,col-1,ans,visited)){

            //System.out.println("hi" + ans + " " +row +" " +col);

            helper(maze,row,col-1,ans+"U",visited);

        }
        visited[row][col] =0;

    }

    private static boolean safe(int[][] maze, int row, int col, String ans, int[][] visited) {
        if(row>=0 && row< maze.length && col>=0 && col< maze.length && visited[row][col] ==0 && maze[row][col] ==1){
            return true;
        }
        return false;
    }
}
