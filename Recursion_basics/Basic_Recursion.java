package DSASheet.Recursion_basics;

import java.util.Arrays;
import java.util.Scanner;

public class Basic_Recursion {
    static Scanner ip = new Scanner(System.in);
    public static void main(String[] args) {
        Problems obj = new Problems();
        while(true){
            System.out.println("1:print name n time");
            System.out.println("2:print 1 to n");
            System.out.println("3:print n to 1");
            System.out.println("4:sum of 1st n numbers");
            System.out.println("5:factorial number");
            System.out.println("6:reverse array");
            System.out.println("7:multiple recursion call : fibanaci series");
            System.out.println("8:Palindrom string");
            System.out.println("\nenter ur choice");
            int choice = ip.nextInt();
        
            
            switch(choice){
                case 1:
                    System.out.println("enter name");
                    ip.nextLine();
                    String name = ip.nextLine();
                    System.out.println("enter a number");
                    int times = ip.nextInt();
                    obj.printName(1,name,times);
                    break;
                case 2:
                    System.out.println("enter a number");
                    int number = ip.nextInt();
                    //obj.printNumber(1,number);
                    //backtracking
                    obj.printNumber_1(number);
                    break;
                case 3:
                    System.out.println("enter a number");
                    int n = ip.nextInt();
                    obj.printNumber_a(1,n);
                    //backtracking
                    //obj.printNumber_a1(n);
                    break;
                case 4:
                    System.out.println("enter a number n : ");
                    int sumN = ip.nextInt();
                    int sumNAns = obj.sumOfN(sumN);
                    System.out.println("sum of n natural num but only learning recursion (we have optimal o(1) using math)" + sumNAns);
                    break;
                case 5:
                    System.out.println("enter a number  ");
                    int fact = ip.nextInt();
                    int factAns = obj.factorial(fact);
                    System.out.println("factorial ans: " + factAns);
                    
                    break;
                case 6:
                    System.out.println("enter size of array");
                    int size = ip.nextInt();
                    int[] arr = new int[size];
                    for (int i=0;i<size;i++){
                        System.out.println("enter number : "+ (i+1));
                        arr[i] = ip.nextInt();
                    }
                    obj.reverseArray(arr,0,size-1);
                    System.out.println("reversed arr" + Arrays.toString(arr));
                    break;
                case 7:
                    System.out.println("enter a number of fibanacci term ");
                    int fibanacci = ip.nextInt();
                    int  nthFibanacci = obj.fibanacciTerm(fibanacci) ;
                    System.out.println("the fibanacci : "+nthFibanacci);
                    break;
                case 8:
                    System.out.println("enter a string ");
                    ip.nextLine();
                    String S = ip.nextLine();
                    boolean  paliAns = obj.isPalindromeStr(0,S) ;
                    System.out.println(paliAns ? " yes" : "no");
                    break;
                default:
                    System.out.println("wrong ip thank you");
                    return;
            }

        }
    }
}

class Problems{

        void printName(int i,String name,int n){
            if(i>n) return ;
            System.out.println(name);
            printName(i+1, name, n);
        }

        void printNumber(int st,int n){
            if(st>n){
                return ;
            }
            System.out.println(st);
            printNumber(st+1,n);
        }
        
        void printNumber_1(int n){
            if(n==0){
                return ;
            }
            printNumber_1(n-1);
            System.out.println(n);
            
        }
        
        void printNumber_a(int st,int n){
            if(st>n){
                return ;
            }
            printNumber_a(st+1,n);
            System.out.println(st);
            
        }
        
        void printNumber_a1(int n){
            if(n==0){
                return ;
            }
            System.out.println(n);
            printNumber_a1(--n);
        }
        
        int  sumOfN(int n){
            if(n==0){
                return 0 ;
            }
            return n + sumOfN(n-1);
        }
        
        int  factorial(int n){
            if(n==1){
                return 1 ;
            }
            return n * factorial(n-1);
        }
        
        void reverseArray(int[] arr,int l,int r){
            if(l>=r){
                return ;
            }
            int t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            reverseArray(arr, l+1, r-1);
        }

        int fibanacciTerm(int n){
            //this is recursion learning not optimal programming we can solve fibanaci in o(n)
            if (n==0) return 0;
            if(n<=1){
                return 1;
            }
            return fibanacciTerm(n-1) + fibanacciTerm(n-2);
        }

        boolean isPalindromeStr(int i,String s){
            if(i>=s.length()/2){
               return true;
            }
            if (s.charAt(i) != s.charAt(s.length() - i - 1)){
                return false;
            }
            return isPalindromeStr(i+1,s);
        }
    }

    // User function Template for Java
    // User function Template for Java

// class Solution_ {
//     ArrayList<Integer> nFibonacci(int N) {
//         // code here
//         int last = 1;
//         int second = 0;
//         int i =2;
//         ArrayList<Integer> ans = new ArrayList<>();
//         ans.add(second);
//         ans.add(last);
//         while(last <= N){
//             int current = last + second;
//             second = last ;
//             last =current;
//             if(last<=N) ans.add(current);
//         }
//         return ans;

//          ArrayList<Integer> ans = new ArrayList<>();
//         int a = 0, b = 1;
//         ans.add(a);
//         if (N >= 1) ans.add(b);
//         //it is   a optimal one 
//         // int c = a + b;
//         // while (c <= N) {
//         //     ans.add(c);
//         //     a = b;
//         //     b = c;
//         //     c = a + b;
//         // }  
//         // return ans;
//     }
// }
// class Solution {
//     ArrayList<Integer> nFibonacci(int N) {
//         // code here
//         int[] arr = new int[N+3];
//         ArrayList<Integer> ans = new ArrayList<>();
//         arr[0] = 0;
//         arr[1] = 1;
//         ans . add(arr[0]);
//         ans . add(arr[1]);
//         int i=2;
//         while(true){
//             arr[i] = arr[i-2] + arr[i-1];
//             if(arr[i]<=N) ans.add(arr[i]);
//             else break;
//             i++;
//         }
//         return ans;
//     }
// }