package DSASheet.Recursion.TUF.Subsequence;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartition {
    public static void main(String[] args) {
        String str = "aaaa";
        List<String> ds = new ArrayList<>();
        helper(0,str,ds);
    }

    private static void helper(int i, String str, List<String> ds) {
        if(i == str.length()){
            System.out.println(ds);
            return;
        }
        for(int a=i;a<str.length();a++){
            if(isvalid(str,i,a)){
                ds.add(str.substring(i,a+1));
                helper(a+1,str,ds);
                ds.removeLast();
            }
        }
    }

    private static boolean isvalid(String str, int i, int a) {
        //System.out.println(str.charAt(i) + " " + str.charAt(a));
        while(i<a){
            if(str.charAt(i) != str.charAt(a)){
                return false;
            }
            i++;
            a--;
        }
        return true;
    }


}
