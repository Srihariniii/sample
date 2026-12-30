class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int k = 1; k <= amount; k++) {
            int mini = Integer.MAX_VALUE;

            for (int coin : coins) {
                if (coin <= k && dp[k - coin] != -1) {
                    mini = Math.min(mini, 1 + dp[k - coin]);
                }
            }

            dp[k] = mini == Integer.MAX_VALUE ? -1 : mini;
        }

        return dp[amount];
    }
}