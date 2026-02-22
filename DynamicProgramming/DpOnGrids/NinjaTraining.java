package DSASheet.DynamicProgramming.DpOnGrids;

import DSASheet.DynamicProgramming.type;

import java.util.Arrays;

public class NinjaTraining {
    public static void main(String[] args) {
        int n=3;
        int[][] arr = {
                {2, 3, 1},
                {2, 5, 8},
                {3, 6, 7}
        };
        int[][] dp = new int[n][4];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }        type type = DSASheet.DynamicProgramming.type.TABULATION;

        int ans = switch (type) {
            case RECURSION -> nt_Recursion(n-1,arr,3);
            case MEMOIZATION -> nt_Memoizaion(n-1,arr,dp,3);
            case TABULATION -> nt_Tabulation(n-1,arr,dp,3);
            //case SPACE_OPTIMIZATION ->cs_SpaceOptimization(n);
            case OTHERS -> 0;
            default ->0;
        };

        System.out.println(ans);
    }

    private static int nt_Tabulation(int n, int[][] arr, int[][] dp, int last) {
        dp[0][0] = Math.max(arr[0][1],arr[0][2]);
        dp[0][1] = Math.max(arr[0][0],arr[0][2]);
        dp[0][2] = Math.max(arr[0][1],arr[0][0]);

        for(int day =1;day<=n;day++){
            for(int i=0;i<3;i++){ // last
                int maxi = 0;
                for(int t=0;t<3;t++){
                    if(t!=i){
                        int points = arr[day][t] + dp[i][t];
                        maxi = Math.max(maxi,points);
                    }
                }
                dp[day][i] = maxi;
            }
        }
        return Math.max(dp[n][0] , Math.max(dp[n][1] , dp[n][2]));
    }

    private static int nt_Memoizaion(int day,int[][] arr , int[][] dp, int last) {
        if(day ==0){
            int maxi=0;
            for(int i=0;i<=2;i++){
                if(i!=last){
                    maxi = Math.max(arr[0][i],maxi);                }
            }
            return maxi;
        }
        if(dp[day][last] != -1) return dp[day][last];
        int maxi=0;
        for(int i=0;i<=2;i++){

            if(i!=last){
                int points = arr[day][i] + nt_Memoizaion(day-1 , arr,dp , i);
                maxi = Math.max(maxi , points);
            }
        }
        return dp[day][last] = maxi;
    }

    private static int nt_Recursion(int day, int[][] arr, int last) {

        if(day ==0){
            int maxi=0;
            for(int i=0;i<=2;i++){
                if(i!=last){
                    maxi = Math.max(arr[0][i],maxi);                }
            }
            return maxi;
        }
        int maxi=0;
        for(int i=0;i<=2;i++){

            if(i!=last){
                int points = arr[day][i] + nt_Recursion(day-1 , arr , i);
                maxi = Math.max(maxi , points);
            }
        }
        return maxi;
    }
}
