package DSASheet.Recursion.TUF;
import java.util.*;
public class GetStrong {
    static  Scanner ip = new Scanner(System.in);
    public static void main(String[] args) {
        output("recursiveAtoi");
    }
    public static void output(String s){
        Solution sol = new Solution();
        switch (s){
            case "recursiveAtoi":
                System.out.println("Enter a atoi string");
                String in = ip.nextLine();
                int ans = sol.recursiveAtoi(in);
                System.out.println(ans);
        }
    }
}

class Solution{
    public int recursiveAtoi(String s){
            return 0;
    }
}
