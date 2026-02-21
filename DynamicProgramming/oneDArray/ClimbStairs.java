package DSASheet.DynamicProgramming.oneDArray;

import DSASheet.DynamicProgramming.type;

import java.util.Arrays;

public class ClimbStairs {
    public static void main(String[] args) {
        int n=20;
        int[] dp = new int[n+1];
        Arrays.fill(dp ,-1);
        type type = DSASheet.DynamicProgramming.type.SPACE_OPTIMIZATION;

        int ans = switch (type) {
            case RECURSION -> cs_Recursion(n);
            case MEMOIZATION -> cs_Memoizaion(n,dp);
            case TABULATION -> cs_Tabulation(n,dp);
            case SPACE_OPTIMIZATION ->cs_SpaceOptimization(n);
            case OTHERS -> 0;
        };

        System.out.println(ans);
    }

    private static int cs_SpaceOptimization(int n) {
        int first=1;
        int second =1;
        for(int i=2;i<=n;i++){
           int current = first + second;
           first = second;
           second=current;
        }
        return second;
    }

    private static int cs_Tabulation(int n, int[] dp) {
        dp[0] = 1;
        int left =0;
        int right =0;
        for(int i=1;i<=n;i++){
            left = dp[i-1];
            if(i>1) right = dp[i-2];
            dp[i] = left + right;
        }
        return dp[n];

    }

    private static int cs_Memoizaion(int n, int[] dp) {
        int left =0;
        int right =0;

        if(n==0) return 1;
        if(dp[n]!=-1) return dp[n];
        left = cs_Recursion(n-1);
        if(n>1) right = cs_Recursion(n-2);
        return dp[n] = left + right;
    }

    private static int cs_Recursion(int n) {
        int left =0;
        int right =0;
        
        if(n==0) return 1;
        left = cs_Recursion(n-1);
        if(n>1) right = cs_Recursion(n-2);
        return left + right;
    }
}
