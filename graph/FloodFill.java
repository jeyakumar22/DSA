package DSASheet.graph;

import java.util.Arrays;
//we can use same ip to change but carfull with cc == nc ip always check and return
public class FloodFill {

    public static void main(String[] args) {

        int[][] image = {
                {1,2,3},
                {2,2,3},
                {2,2,3}
        };
        int sr = 1;
        int sc = 1;
        int cc  = image[sr][sc];
        int nc = 2;
        int[][] ans = image;
        //very imp
        if(cc == nc){
            System.out.println(ans);
        }
        fdfs(sr,sc,image,ans,cc,nc);
        for(int i=0;i<ans.length;i++){
            System.out.println(Arrays.toString(ans[i]));
        }

    }

    private static void fdfs(int sr, int sc, int[][] image, int[][] ans,int cc,int nc) {
        ans[sr][sc] = nc;

        int[] dr = {-1,0,1,0};
        int[] dc = {0,1,0,-1};

        for(int i=0;i<4;i++){
            int r = dr[i]+sr;
            int c = dc[i]+sc;

            if(r>=0 && r<image.length && c>=0 && c<image[0].length && image[r][c] == cc && ans[r][c] !=nc){
                fdfs(r,c,image,ans,cc,nc);
            }
        }
    }
}
