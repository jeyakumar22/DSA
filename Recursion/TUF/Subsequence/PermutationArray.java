package DSASheet.Recursion.TUF.Subsequence;

import java.util.Arrays;

import static DSASheet.array.array_medium.swap;

public class PermutationArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        boolean[] freq = new boolean[arr.length];
        int[] ds = new int[arr.length];
        helper(freq,arr,ds,0);
        //swapHelper(arr,0);
    }

    private static void swapHelper(int[] arr, int i) {
        if(i==arr.length){
            System.out.println(Arrays.toString(arr));
        }
        for(int j=i;j<arr.length;j++){
            swap(arr,j,i);
            swapHelper(arr,i+1);
            swap(arr,j,i);
        }
    }

    private static void helper(boolean[] freq, int[] arr, int[] ds, int p) {
        if(p == arr.length){
            System.out.println(Arrays.toString(ds));
            return ;
        }
        for(int i=0;i<arr.length;i++){
            if(!freq[i]){
                ds[p]=arr[i];
                freq[i] = true;
                helper(freq,arr,ds,p+1);
                freq[i] = false;
            }
        }
    }
}
