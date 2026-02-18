package DSASheet.Revision;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Revision {

    public static void main(String[] args) {

        String ip = "aaaabbbbjfdslkaj";
        //countLetters(ip);
        int[] arr = {8,7,6,5,3,4,5,7,8,5,4,6,6,78,8,6,5,3};
        //evenOddpositionSort(arr);
        String xpattern = "program";
        //xpatternprint(xpattern);
        //complexPattern(4,7);
        //gcd(4,1);
        //selectionSort(arr);
        //bubbleSort(arr);
//      insersionSort(arr);
        //mergeSort(arr,0,arr.length-1);
        //System.out.println(Arrays.toString(arr));

        //intersec(new int[]{3,7,9},new int[]{1,2,3,4,5,7,9});

        //subarrsum(new int[]{1,2,3,1,1,1},3);
        subarrsumneg(new int[]{-1,-2,1,1,1,-1,1},0);


    }

    private static void subarrsumneg(int[] arr, int k) {
        Map<Integer , Integer> mp = new HashMap<>();
        int sum=0;
        int max = -1;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum==k){
                max = i+1;
            }
            int rem = sum-k;
            if(mp.containsKey(rem)){
                int m = i-mp.get(rem);
                max = Math.max(m,max);
            }
            if(!mp.containsKey(sum)) {
                mp.put(sum, i);
            }

        }
        System.out.println(max);
    }

    private static void subarrsum(int[] arr, int k) {
        int sum=0;
        int l=0;
        int max=-1;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum>k){
                sum=sum-arr[l];
                l++;
            }
            if(sum ==k){
                max = Math.max(i-l+1,max);
            }

        }
        System.out.println(max);
    }

    private static void intersec(int[] a, int[] b) {
        int i=0;
        int j=0;
        while(i<a.length && j<b.length ){
            if(a[i] == b[j]){
                System.out.println(a[i]);
                i++;
                j++;
            }
            else if(a[i]< b[j]){
                i++;
            }
            else{
                j++;
            }

        }
    }

    private static void mergeSort(int[] arr,int l ,int h) {
        if(l<h){
            int mid = (l+h)/2;
            mergeSort(arr,l,mid);
            mergeSort(arr,mid+1,h);
            merging(arr,l,mid,h);
        }

    }

    private static void merging(int[] arr, int l, int mid, int h) {
        int i=l;
        int j=mid+1;
        int[] temp = new int[h-l+1];
        int p=0;
        while(i<=mid && j<=h){
            if(arr[i] <= arr[j]){
                temp[p++] = arr[i];
                i++;
            }
            else{
                temp[p++] = arr[j];
                j++;
            }
        }
        while(i<=mid){
            temp[p++] = arr[i];
            i++;
        }
        while(j<=h){
            temp[p++]= arr[j];
            j++;
        }

        for(int k=0;k<temp.length;k++)
        {
            arr[k+l] = temp[k];
        }
    }

    private static void insersionSort(int[] arr) {
        arr = new int[]{5,2,7,9,3,6,8,0,2,3,44,6,9,6,3,0};
        for(int i=1;i<arr.length;i++){
            int j=i;
            while(j>0 && arr[j] < arr[j-1]){
                int t=arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = t;

                j--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void bubbleSort(int[] arr) {
        arr = new int[]{1,2,6,9,5,3,5,8,9,8,6,3,2,3,45,5,7,8,};
        for(int i=0;i<arr.length;i++){
            boolean swap = true;
            for(int j=0;j+1<arr.length-i;j++){
                if(arr[j] > arr[j+1]){
                    int t=arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = t;
                    swap = false;
                }
            }
            if(swap) break;
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void selectionSort(int[] arr) {
        arr = new int[]{1, 4, 2, 5, 3, 6, 7, 9,1,2,5,7,4,2,6,8};
        for(int i=0;i<arr.length;i++){
            int min = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[min] > arr[j]){
                    min=j;
                }
            }
            int t = arr[i];
            arr[i] = arr[min];
            arr[min] =t;

        }
        System.out.println(Arrays.toString(arr));

    }

    static void countLetters(String s){
        int i=1;
        char pre = s.charAt(0);

        int c=1;
        String ans = "";
        while(i<s.length()){
            char curr = s.charAt(i);
            if(curr == pre) c++;
            else {
                ans += pre+"" +(c+"");
                pre= curr;
                c=1;
            }
            i++;
        }
        ans += pre+"" +c+"";
        System.out.println(ans);
    }

    //use 2 separate loop can be easy
    static void evenOddpositionSort(int[] arr){

            for(int i=0;i<arr.length;i++){
                if(i%2==0){
                    for(int j=0;j+2<arr.length;j+=2){
                        if(arr[j] > arr[j+2]){
                            int t=arr[j];
                            arr[j] = arr[j+2];
                            arr[j+2] = t;
                        }
                    }
                }
                else{
                    for(int j=1;j+2<arr.length;j+=2){
                        if(arr[j] < arr[j+2]){
                            int t=arr[j];
                            arr[j] = arr[j+2];
                            arr[j+2] = t;
                        }
                    }
                }

            }
            System.out.println(Arrays.toString(arr));

        }

    static void xpatternprint(String s){
        for(int i=0;i<s.length();i++) {
            for (int j = 0; j < s.length(); j++) {
                if (i == j) System.out.print(s.charAt(i));
                else if (i == s.length() - 1 - j ) System.out.print(s.charAt(s.length() - 1 - j));
                else {
                    System.out.print(" ");
                }
            }
            System.out.println(" ");
        }
    }

    static void complexPattern(int N, int M) {
        for (int i = 0; i <= M; i++) {       // rows
            for (int j = 0; j <= N; j++) {   // columns
                // Compute layer number
                int top = i;
                int bottom = M - i;
                int left = j;
                int right = N - j;

                int layer = Math.min(Math.min(top, bottom), Math.min(left, right));

                // Decide X or 0
                if (layer % 2 == 0) {
                    System.out.print("X ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    private static void gcd(int a, int b) {

        while(a>0 && b>0){
            if(a>b){
                a=a%b;
            }
            else{
                b=b%a;
            }
        }
        if(a==0) System.out.println(b);
        else System.out.println(a);;

    }

}
