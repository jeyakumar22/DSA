package DSASheet.DynamicProgramming.oneDArray;

import DSASheet.DynamicProgramming.type;

import java.util.Arrays;


public class FrogJump {
    public static void main(String[] args) {
        int n=4;
        int[]arr ={15, 4, 1, 14, 15};

        int[] dp = new int[n+1];
        Arrays.fill(dp ,-1);
        type type = DSASheet.DynamicProgramming.type.OTHERS;

        int ans = switch (type) {
            case RECURSION -> fj_Recursion(n,arr);
            case MEMOIZATION -> fj_Memoizaion(n,arr,dp);
            case TABULATION -> fj_Tabulation(n,arr,dp);
            case SPACE_OPTIMIZATION ->fj_SpaceOptimization(n,arr);
            case OTHERS -> fj_kjump(n,arr,3,dp);
        };

        System.out.println(ans);
    }

    private static int fj_kjump(int n, int[] arr,int k,int[] dp) {
        if(n==0) return 0;
        if(n==1) return 0;
        dp[0] =0;
        dp[1] =absoulute(arr[1] - arr[0]);
        for(int i=2;i<=n;i++){
            int current=Integer.MAX_VALUE;
            for(int j=1;j<=k;j++){
                if(i-j >=0) {
                    int left = absoulute(arr[i]-arr[i-j]) +dp[i-j];
                    current = Math.min(left , current);
                }

            }
            dp[i]=current;
        }
        return dp[n];
    }

    private static int fj_SpaceOptimization(int n,int[] arr) {
        if(n==0) return 0;
        if(n==1) return 0;
        int first = 0;
        int second = absoulute(arr[1] - arr[0]);;
        for(int i=2;i<=n;i++){
            int left = absoulute(arr[i]-arr[i-1]) + second;
            int right =  absoulute(arr[i] -arr[i-2]) + first;
            int current = Math.min(left , right);

            first = second;
            second = current;
        }
        return second;
    }

    private static int fj_Tabulation(int n, int[] arr, int[] dp) {
        dp[0] =0;
        dp[1] =absoulute(arr[1] - arr[0]);
        int right=Integer.MAX_VALUE;
        for(int i=2;i<=n;i++){
            int left = absoulute(arr[i]-arr[i-1]) + dp[i-1];
            if(i>1) right = absoulute(arr[i] -arr[i-2]) + dp[i-2];
            dp[i] = Math.min(left , right);
        }
        return dp[n];
    }

    private static int fj_Memoizaion(int n, int[] arr, int[] dp) {
        if(n==0) return 0;
        int right=Integer.MAX_VALUE;
        if(dp[n]!=-1) return dp[n];
        int left = absoulute(arr[n] - arr[n-1]) + fj_Recursion(n-1 , arr);
        if(n>1) right = absoulute(arr[n] - arr[n-2]) + fj_Recursion(n-2 , arr);

        return dp[n] =  Math.min(left , right);
    }

    private static int fj_Recursion(int n , int[] arr) {
        if(n==0) return 0;
        int right=Integer.MAX_VALUE;

        int left = absoulute(arr[n] - arr[n-1]) + fj_Recursion(n-1 , arr);
        if(n>1) right = absoulute(arr[n] - arr[n-2]) + fj_Recursion(n-2 , arr);

        return Math.min(left , right);
    }

    private static int absoulute(int i) {
        if(i>0) return i;
        return i *-1;
    }


}
