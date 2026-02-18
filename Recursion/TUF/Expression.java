package DSASheet.Recursion.TUF;

import java.util.ArrayList;
import java.util.List;

public class Expression {
    public static void main(String[] args) {
        String num = "123";
        int target = 6;
        List<String> ans = new ArrayList<>();
        addOperators(num, target,ans,0,"");
        System.out.println(ans);
    }

    private static void addOperators(String num, int target, List<String> ans, int p,String ds) {

    }
}
