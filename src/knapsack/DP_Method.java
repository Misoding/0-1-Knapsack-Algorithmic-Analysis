package knapsack;

public class DP_Method {

    public int solve(int capacity, int[] weights, int[] values) {
        int n = weights.length;

        int[] dp = new int[capacity + 1];

        for (int i = 0; i < n; i++) {

            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }
}