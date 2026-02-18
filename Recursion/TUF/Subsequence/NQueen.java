package DSASheet.Recursion.TUF.Subsequence;

import java.util.ArrayList;

public class NQueen {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> ans = new ArrayList<>();
        int n=5;
        char[][] ds = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                ds[i][j] ='.';
            }
        }
        queen(0, ans, ds,n);
        //System.out.println(ans);

    }

    private static void queen(int col, ArrayList<ArrayList<String>> ans, char[][] ds, int n) {
        if(col ==n){
            ArrayList<String> temp = new ArrayList<>();
            for(int i=0;i<ds.length;i++){
                temp.add(new String(ds[i]));
            }
            ans.add(temp);
            System.out.println(ans);
            return;
        }
        for(int row =0;row<n;row++){
            if(isPlaceable(row,col,ds)){
                ds[row][col] = 'q';
                queen(col+1,ans,ds,n);
                ds[row][col] ='.';
            }
        }
    }

    private static boolean isPlaceable(int row, int col, char[][] ds) {
        int r = row;
        int c=col;
        //System.out.println(r + " "+c);
        while(c>=0){
            if(ds[r][c] =='q'){
                return false;
            }
            c--;
        }
        int rr = row;
        int cc = col;
        while(rr<ds.length && cc>=0){
            if(ds[rr][cc] == 'q') return false;
            rr++;
            cc--;
        }

        int rrr = row;
        int ccc = col;
        while(rrr>=0 && ccc>=0){
            if(ds[rrr][ccc] == 'q') return false;
            rrr--;
            ccc--;
        }
        return true;
    }


}

//optimal aproch
/*List<List<String>> ans = new ArrayList<>();
char[][] ds = new char[n][n];
        for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
ds[i][j] ='.';
        }
        }
int [] rowHash = new int[n];
int [] lowerDiagnal = new int[2*n -1];
int [] upperDiagnal = new int[2*n-1];

helper(0,n,ans,ds,rowHash,lowerDiagnal,upperDiagnal);
        return ans;
    }
void helper(int col , int n,List<List<String>> ans,char[][] ds,int[] rowHash,int[] lowerDiagnal ,int[] upperDiagnal){


    if(col ==n){
        ArrayList<String> temp = new ArrayList<>();
        for(int i=0;i<n;i++){
            temp.add(new String (ds[i]));
        }
        ans.add(temp);
        return;
    }

    for(int row=0;row<n;row++){
        if(rowHash[row]==0  && lowerDiagnal[row+col]==0 && upperDiagnal[n-1 + col -row] ==0)            {

            ds[row][col] ='Q';
            rowHash[row] =1;
            lowerDiagnal[row + col] = 1;
            upperDiagnal[n-1 + col -row] = 1;
            helper(col+1,n,ans,ds,rowHash,lowerDiagnal,upperDiagnal);
            ds[row][col] ='.';
            rowHash[row] =0;
            lowerDiagnal[row + col] = 0;
            upperDiagnal[n-1 + col -row] = 0;

        }
    }
}*/

