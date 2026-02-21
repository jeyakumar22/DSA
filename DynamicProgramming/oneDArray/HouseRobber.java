package DSASheet.DynamicProgramming.oneDArray;

// this is Maximum sum of non adjecent follow up here circular arr so dont pick 0 and n element

//So the aproch will be calculate same method 0 to n-1 is one arr and 1 to n is one arr return max of it
public class HouseRobber {
    public static void main(String[] args) {

        int[] nums = {2, 3, 2,4};

        int result = rob(nums);

        System.out.println("Maximum money: " + result);
    }

    public static int rob(int[] nums) {

        int n = nums.length;

        if (n == 0) return 0;
        if (n == 1) return nums[0];

        int case1 = max(nums, 0, n - 2);
        int case2 = max(nums, 1, n - 1);

        return Math.max(case1, case2);
    }

    private static int max(int[] nums, int start, int end) {

        int prev = 0;   // max till previous house
        int prev2 = 0;  // max till house before previous

        for (int i = start; i <= end; i++) {

            int take = nums[i] + prev2;
            int notTake = prev;

            int current = Math.max(take, notTake);

            prev2 = prev;
            prev = current;
        }

        return prev;
    }
}
