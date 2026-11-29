class Solution {
    public int change(int amount, int[] coins) {
        int[][] memo = new int[coins.length][amount + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        
        return countWays(0, amount, coins, memo);
    }

    private int countWays(int index, int remaining,int[] coins, int[][] dp) {
        // Successfully formed the amount
        if (remaining == 0) return 1;

        // No coins left
        if (index == coins.length) return 0;

        if(dp[index][remaining] != -1) return dp[index][remaining];

        // Choice 1: Exclude current coin
        int exclude = countWays(index + 1, remaining, coins, dp);

        // Choice 2: Include current coin
        int include = 0;

        if (coins[index] <= remaining) {
            include = countWays(index, remaining - coins[index], coins, dp);
        }

        return dp[index][remaining] = include + exclude;
    }
}
