class Solution {

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) return nums[0];

        int[] dp1 = new int[n];
        Arrays.fill(dp1, -1);

        int case1 = solve(nums, 0, n - 2, dp1);

        int[] dp2 = new int[n];
        Arrays.fill(dp2, -1);

        int case2 = solve(nums, 1, n - 1, dp2);

        return Math.max(case1, case2);
    }

    private int solve(int[] nums, int start, int i, int[] dp) {
        if (i < start) return 0;

        if (dp[i] != -1) return dp[i];

        int rob = nums[i] + solve(nums, start, i - 2, dp);

        int skip = solve(nums, start, i - 1, dp);

        return dp[i] = Math.max(rob, skip);
    }
}
