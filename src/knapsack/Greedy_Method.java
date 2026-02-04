package knapsack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Greedy_Method {


    private static class Item implements Comparable<Item> {
        double ratio;
        int weight;
        int value;

        public Item(int weight, int value) {
            this.weight = weight;
            this.value = value;
            this.ratio = (double) value / weight;
        }

        @Override
        public int compareTo(Item other) {

            return Double.compare(other.ratio, this.ratio);
        }
    }

    public int solve(int capacity, int[] weights, int[] values) {
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] > 0) {
                items.add(new Item(weights[i], values[i]));
            }
        }


        Collections.sort(items);

        int totalVal = 0;
        int currentW = 0;

        for (Item item : items) {
            if (currentW + item.weight <= capacity) {
                currentW += item.weight;
                totalVal += item.value;
            }
        }
        return totalVal;
    }
}