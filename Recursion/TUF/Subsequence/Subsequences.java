package DSASheet.Recursion.TUF.Subsequence;

import java.util.ArrayList;
import java.util.Scanner;

public class Subsequences {
    static Scanner ip = new Scanner(System.in);
    public static void main(String[] args) {
        output("SubsequenceWithSumK");
    }
    public static void output(String s){
        SubsequenceSol sol = new SubsequenceSol();
        switch (s){

            case "PrintAllSubsequenceNum":
                System.out.println("Enter array size:");
                int n = ip.nextInt();

                int[] arr = new int[n];

                System.out.println("Enter elements:");
                for (int i = 0; i < n; i++) {
                    arr[i] = ip.nextInt();
                }
                sol.printAllSubseqNum(arr);

            case "SubsequenceWithSumK" :
                int[] arr2 = {1,2,1,2};
                int t =2;
                sol.SubsequenceWithSumK(0,arr2,t);
                sol.oneSubSequenceWithSumK(0,arr2,t);
                
        }
    }


}

class SubsequenceSol{
    //1.Print all Subsequence
    public void printAllSubseqNum(int[] arr) {
        int n = arr.length;

       /* // using arr
        int[][] ans = new int[(int) Math.pow(2, n)][];
        int[] ds = new int[n];
        int[] p1 = {0};  // mutable row index

        // Generate subsequences
        subSequence(0, arr, ans, ds, p1, 0);

        // Print all stored subsequences
        for (int i = 0; i < p1[0]; i++) {
            System.out.println(Arrays.toString(ans[i]));
        }*/

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> ds = new ArrayList<>();
        printSubsequence(0,arr,ans,ds);
        System.out.println(ans);
    }

    private void printSubsequence(int i, int[] arr, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds) {
        if(i == arr.length){
            ans.add(new ArrayList<>(ds));
            return ;
        }
        ds.add(arr[i]);
        printSubsequence(i+1,arr,ans,ds);
        ds.removeLast();
        printSubsequence(i+1,arr,ans,ds);
    }

    //using arr
    /*private void subSequence(int i, int[] arr, int[][] ans, int[] ds, int[] p1, int p) {
        if (i == arr.length) {
            // store only the first p elements to avoid extra zeros
            ans[p1[0]++] = Arrays.copyOf(ds, p);
            return;
        }

        // Include current element
        ds[p] = arr[i];
        subSequence(i + 1, arr, ans, ds, p1, p + 1);

        // Exclude current element
        subSequence(i + 1, arr, ans, ds, p1, p);
    }*/

    //2.subsequence sum =k;
    public void SubsequenceWithSumK(int i, int[] arr2, int t) {
       ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
       ArrayList<Integer> ds = new ArrayList<>();
       helperSumK(i,arr2,t,ans,ds);
        System.out.println(ans);
    }

    private void helperSumK(int i, int[] arr2, int t, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds) {
        if(i == arr2.length){
            if(t == 0){
                ans.add(new ArrayList<>(ds));
            }
            return ;
        }

        if(t>=arr2[i]){
            ds.add(arr2[i]);
            helperSumK(i+1,arr2,t-arr2[i],ans,ds);
            ds.removeLast();
        }

        helperSumK(i+1,arr2,t,ans,ds);

    }

    public void oneSubSequenceWithSumK(int i, int[] arr2, int t) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> ds = new ArrayList<>();
        onehelperSumK(i,arr2,t,ans,ds);
        System.out.println(ans);
    }

    private boolean onehelperSumK(int i, int[] arr2, int t, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds) {
        if(i == arr2.length){
            if(t == 0){
                ans.add(new ArrayList<>(ds));
                return true;
            }
            return false;
        }

        if(t>=arr2[i]){
            ds.add(arr2[i]);
            if(onehelperSumK(i + 1, arr2, t - arr2[i], ans, ds)){
                return true;
            }
            ds.removeLast();
        }

       if(onehelperSumK(i + 1, arr2, t, ans, ds)){
            return true;
        }
       return false;
    }
}