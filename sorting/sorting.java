package DSASheet.sorting;
import java.util.Arrays;
import java.util.Scanner;

public class sorting {

    static Scanner ip = new Scanner(System.in);
    public static void main(String[] args) {
        SortingAlgo obj = new SortingAlgo();
        while(true){
            System.out.println("1:Selection Sort");
            System.out.println("2:insertion Sort");
            System.out.println("3:bubble sort");
            System.out.println("4:gcd of  number ");
            System.out.println("5:armstrong number check ");
            System.out.println("6:prime number check ");
            System.out.println("\nenter ur choice");
            int choice = ip.nextInt();
            
            
            System.out.println("enter size of arr");
            int sortingArrSize = ip.nextInt();
            int[] sortArr = new int[sortingArrSize];
            for(int i=0;i<sortingArrSize;i++){
                sortArr[i] = ip.nextInt();
            }
            switch(choice){
                case 1:
                    System.out.println("arr :" + Arrays.toString(sortArr));
                    SortingAlgo.SelectionSort(sortArr);
                    System.out.println("arr :" + Arrays.toString(sortArr));
                    break;
                case 2:
                    System.out.println("arr :" + Arrays.toString(sortArr));
                    SortingAlgo.insertionSort(sortArr);
                    System.out.println("arr :" + Arrays.toString(sortArr));
                    break;
                case 3:
                    System.out.println("arr :" + Arrays.toString(sortArr));
                    obj.bubbleSort(sortArr);
                    System.out.println("arr :" + Arrays.toString(sortArr));
                    break;
                default:
                    System.out.println("wrong ip thank you");
                    return;
            }

        }
    }
}

class SortingAlgo{
    
    //selection sort 
    static void SelectionSort(int arr[]){

        for(int i=0;i<arr.length-1;i++){
            int min = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] < arr[min]){
                    min = j;
                } 
            }
            swap(arr,i,min);
        }
    }
    static  void swap(int[] arr,int i,int j){
        int t=arr[i];
        arr[i] = arr[j];
        arr[j]=t;
    }

    //insertion sort 
    static void insertionSort(int arr[]){

        for(int i=1;i<arr.length;i++){
            int j = i;
            while(j-1>=0 && arr[j]<arr[j-1]){
                swap(arr,j,j-1);
                j--;
            }
        }
    }

    //bubble sort
    void bubbleSort(int arr[]){
            for(int i=0;i<arr.length;i++){
                boolean swap = false;
                for(int j=0;j+1<arr.length-i;j++){
                    if(arr[j+1]>arr[j]){
                        swap(arr, j+1, j);
                        swap=true;
                    }
                }
                if(!swap) return;
            }
    }

    //mergesort
     public static void mergesort(int[] arr, int l, int h) {
        if (l >= h) return;
        int m = (l + h) / 2;
        mergesort(arr, l, m);
        mergesort(arr, m + 1, h);
        merge(arr, l, m, h);
    }

    public static void merge(int[] arr, int l, int m, int h) {
        int[] temp = new int[h - l + 1];
        int i = l;
        int j = m + 1;
        int k = 0;

        while (i <= m && j <= h) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= m) {
            temp[k++] = arr[i++];
        }

        while (j <= h) {
            temp[k++] = arr[j++];
        }

        // Copy back to original array
        for (int x = 0; x < temp.length; x++) {
            arr[l + x] = temp[x];
        }
    }
}
