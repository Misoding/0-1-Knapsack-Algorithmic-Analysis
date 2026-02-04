package knapsack;

public class Backrack_Method {

    public int solve(int capacity, int[] weights, int[] values) {
        return backtrackRecursive(0, capacity, weights, values);
    }

    private int backtrackRecursive(int weightId, int curWeight, int[] weights, int[] values) {

        if (weightId == weights.length || curWeight == 0) {
            return 0;
        }


        if (weights[weightId] > curWeight) {
            return backtrackRecursive(weightId + 1, curWeight, weights, values);
        }


        int include = values[weightId] + backtrackRecursive(weightId + 1, curWeight - weights[weightId], weights, values);
        int exclude = backtrackRecursive(weightId + 1, curWeight, weights, values);

        return Math.max(include, exclude);
    }
}