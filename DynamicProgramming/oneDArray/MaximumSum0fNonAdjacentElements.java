package DSASheet.DynamicProgramming.oneDArray;

import DSASheet.DynamicProgramming.type;

import java.util.Arrays;

public class MaximumSum0fNonAdjacentElements {
    public static void main(String[] args) {
        int n=4;
        int[]arr ={2, 1, 4, 9,10};
        int[] dp = new int[n+1];
        Arrays.fill(dp ,-1);
        type type = DSASheet.DynamicProgramming.type.SPACE_OPTIMIZATION;

        int ans = switch (type) {
            case RECURSION -> ms_Recursion(4,arr);
            case MEMOIZATION -> ms_Memoizaion(4,arr,dp);
            case TABULATION -> ms_Tabulation(arr,dp);
            case SPACE_OPTIMIZATION ->ms_SpaceOptimization(arr);
            case OTHERS -> 0;


        };

        System.out.println(ans);
    }

    private static int ms_SpaceOptimization(int[] arr) {
        int first = 0;
        int second = arr[0];
        for(int i=1;i<arr.length;i++){
            int p = arr[i] + first;
            int np = second;
            int current = Math.max(p,np);

            first = second;
            second = current;
        }
        return second;
    }

    private static int ms_Tabulation(int[] arr, int[] dp) {
        dp[0] = arr[0];
        for(int i=1;i<arr.length;i++){
            int p = arr[i];
            if(i>1) p = arr[i] + dp[i-2];
            int np = dp[i-1];
            dp[i] = Math.max(p,np);
        }
        return dp[arr.length-1];
    }

    private static int ms_Memoizaion(int i, int[] arr, int[] dp) {
        if (i < 0) return 0;

        // Only one element
        if (i == 0) return arr[0];

        // Return memoized result
        if (dp[i] != -1) return dp[i];

        // Pick current and move 2 back
        int pick = arr[i] + ms_Memoizaion(i-2,arr,  dp);

        // Don't pick current, move 1 back
        int notPick = ms_Memoizaion(i-1 ,arr, dp);

        // Memoize and return result
        return dp[i] = Math.max(pick, notPick);
    }

    private static int ms_Recursion(int i, int[] arr) {

        if(i == 0) return arr[0];
        if(i<0) return 0;
        int a =arr[i] + ms_Recursion(i-2,arr);
        int b =ms_Recursion(i-1,arr);
        return Math.max(a,b);

    }
}
