package DSASheet.Math;

import java.util.ArrayList;
import java.util.Scanner;

class math{
    static Scanner ip = new Scanner(System.in);
    public static void main(String[] args) {
        Problems obj = new Problems();
        while(true){
            System.out.println("1:count digit");
            System.out.println("2:reverse number");
            System.out.println("3:palindrom number check");
            System.out.println("4:gcd of  number ");
            System.out.println("5:armstrong number check ");
            System.out.println("6:prime number check ");
            System.out.println("\nenter ur choice");
            int choice = ip.nextInt();
            
            switch(choice){
                case 1:
                    System.out.println("enter a number");
                    int countDigit = ip.nextInt();
                    int countDigitAns = obj.count(countDigit);
                    System.out.println("no of digits: "+countDigitAns);
                    break;
                case 2:
                    System.out.println("enter a number");
                    int reverse = ip.nextInt();
                    int revereseNumAns = obj.reverse(reverse);
                    System.out.println("reversed num: "+revereseNumAns);
                    break;
                case 3:
                    System.out.println("enter a number");
                    int palindromeNum = ip.nextInt();
                    boolean palindromeAns = obj.isPalindromNum(palindromeNum);
                    System.out.println(palindromeAns ?"yes palindrome" :"not  palindrome");
                    break;
                case 4:
                    System.out.println("enter a number 1 : ");
                    int gcdNum1 = ip.nextInt();
                    System.out.println("enter a number 2 : ");
                    int gcdNum2 = ip.nextInt();
                    int gcdAns = obj.gcd(gcdNum1,gcdNum2);
                    int gcdOptimalAns = obj.gcdVeryOptimal(gcdNum1,gcdNum2);
                    System.out.println("gcd of 2 num is: "+gcdAns);
                    System.out.println("gcd of 2 num is: "+gcdOptimalAns);
                    break;
                case 5:
                    System.out.println("enter a number  ");
                    int arm = ip.nextInt();
                    boolean armStrongNumAns = obj.armStrong(arm) ;
                    System.out.println(armStrongNumAns ?"yes armstrong num" :"not  armstrong num");
                    
                    break;
                case 6:
                    System.out.println("enter a number  ");
                    int divisors = ip.nextInt();
                    ArrayList<Integer> divisorAns = obj.divisor(divisors) ;
                    System.out.println(divisorAns);
                    
                    break;
                case 7:
                    System.out.println("enter a number  ");
                    int prime = ip.nextInt();
                    boolean isPrime = obj.isPrimeNO(prime) ;
                    System.out.println(isPrime ? " yes a prime no" : " not a prime no");
                    
                    break;
                default:
                    System.out.println("wrong ip thank you");
                    return;
            }

        }
    }
}

class Problems{

        public int count(int n){
            int c=0;
            while(n>0){
                c++;
                n=n/10;
            }
        return c;
        }
        public int reverse(int n){
            int rev=0;
            while(n>0){
                int rem=n%10;
                rev=rev*10 +rem;
                n=n/10;
            }
        return rev;
        }
        public boolean isPalindromNum(int n){
            int org =n;
            int rev=0;
            while(n>0){
                int rem=n%10;
                rev=rev*10 +rem;
                n=n/10;
            }
        return rev==org;
        }
        public int gcd(int n,int m){
            
            while(n>0 && m>0){
                if(n>m) n=n%m;
                else m=m%n;
            }
            if(n==0) return m;
            return n;
        
        }
        public int gcdVeryOptimal(int n,int m){
            while(m!=0){
                int temp = m;
                m=n%m;
                n=temp;
            }
            return n;
        
        }
        public boolean armStrong(int n){
            int org = n;
            int len=count(n);
            int sum=0;
            while(n>0){
                int rem = n%10;
                sum+=power(rem,len);
                n/=10;
            }
            return sum == org;
        
        }
         int power(int bot, int top) {
            int pow = 1;
            while(top>0){
                if(top%2==1) {
                    pow*=bot;
                    top--;
                }
                else{
                    bot*=bot;
                    top=top/2;
                }
            }
            System.out.println("power"+pow);
            return pow;
        }
         ArrayList<Integer> divisor(int n) {
            ArrayList<Integer> ans = new ArrayList<>();
            for(int i=1;i*i<=n;i++){
                    if((n%i)==0) {
                        ans.add(i);
                        if((n/i) !=i) ans.add(n/i);
                    }
                    System.out.println("print"+ i + " " + n/i);
            }
            return ans;
        }
        boolean isPrimeNO(int n) {
            for(int i=2;i*i<n;i++){
                    if(n%i == 0) return false;
            }
            return true;
        }

}