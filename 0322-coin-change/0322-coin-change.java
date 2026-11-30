class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp, -2); // -2 is random

        int ans = solve(coins, amount, dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    int solve(int[] coins, int amt, int[] dp){
        if(amt == 0) return 0;
        if(amt < 0) return Integer.MAX_VALUE;

        if(dp[amt] != -2) return dp[amt];

        int min = Integer.MAX_VALUE;

        for(int coin: coins){
            int res = solve(coins, amt-coin, dp);

            if(res != Integer.MAX_VALUE){
                min = Math.min(min, 1+res);
            }
        }
        
        dp[amt] = min;
        return min;
    }
}