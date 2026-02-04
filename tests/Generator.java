package tests;

import knapsack.Produs;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Generator {
    private final Random rand;
    private static final int MAX_WEIGHT_RANGE = 1000;

    public enum InstanceType {
        UNCORRELATED,
        WEAKLY_CORRELATED,
        STRONGLY_CORRELATED,
        INVERSE_STRONGLY_CORRELATED,
        ALMOST_STRONGLY_CORRELATED,
        SUBSET_SUM
    }

    public Generator(long seed) {
        this.rand = new Random(seed);
    }

    private List<Produs> generateUncorrelated(int n, int range) {
        List<Produs> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int w = rand.nextInt(range) + 1;
            long v = rand.nextInt(range) + 1;
            items.add(new Produs(i, w, v));
        }
        return items;
    }

    private List<Produs> generateWeaklyCorrelated(int n, int range) {
        List<Produs> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int w = rand.nextInt(range) + 1;
            int variation = range / 10;
            if (variation == 0) variation = 1;
            long v = w + (rand.nextInt(2 * variation + 1) - variation);
            if (v <= 0) v = 1;
            items.add(new Produs(i, w, v));
        }
        return items;
    }

    private List<Produs> generateStronglyCorrelated(int n, int range) {
        List<Produs> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int w = rand.nextInt(range) + 1;
            long v = w + 10;
            items.add(new Produs(i, w, v));
        }
        return items;
    }

    private List<Produs> generateInverseStronglyCorrelated(int n, int range) {
        List<Produs> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            long v = rand.nextInt(range) + 1;
            int w = (int)v + 10;
            items.add(new Produs(i, w, v));
        }
        return items;
    }

    private List<Produs> generateAlmostStronglyCorrelated(int n, int range) {
        List<Produs> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int w = rand.nextInt(range) + 1;
            int noise = range / 500;
            if (noise == 0) noise = 1;
            long v = w + 10 + (rand.nextInt(2 * noise + 1) - noise);
            if (v <= 0) v = 1;
            items.add(new Produs(i, w, v));
        }
        return items;
    }

    private List<Produs> generateSubsetSum(int n, int range) {
        List<Produs> items = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int w = rand.nextInt(range) + 1;
            long v = w;
            items.add(new Produs(i, w, v));
        }
        return items;
    }

    public void generateProgressiveTestsCSV(String filename, int maxSteps) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("TestID,Type,N,Capacity,OptimalRange,Items(w:v|...)\n");

            int testID = 0;
            int n = 1;
            int stepsCount = 0;

            while (n <= 10000 && stepsCount < maxSteps) {

                for (InstanceType type : InstanceType.values()) {

                    List<Produs> items = switch (type) {
                        case UNCORRELATED -> generateUncorrelated(n, MAX_WEIGHT_RANGE);
                        case WEAKLY_CORRELATED -> generateWeaklyCorrelated(n, MAX_WEIGHT_RANGE);
                        case STRONGLY_CORRELATED -> generateStronglyCorrelated(n, MAX_WEIGHT_RANGE);
                        case INVERSE_STRONGLY_CORRELATED -> generateInverseStronglyCorrelated(n, MAX_WEIGHT_RANGE);
                        case ALMOST_STRONGLY_CORRELATED -> generateAlmostStronglyCorrelated(n, MAX_WEIGHT_RANGE);
                        case SUBSET_SUM -> generateSubsetSum(n, MAX_WEIGHT_RANGE);
                    };

                    long totalWeight = 0;
                    for (Produs item : items) totalWeight += item.weight;
                    long capacity = totalWeight / 2;

                    if (capacity > 1000000) capacity = 1000000;
                    if (capacity < 1) capacity = 1;

                    StringBuilder sb = new StringBuilder();
                    sb.append(testID).append(",")
                            .append(type.name()).append(",")
                            .append(n).append(",")
                            .append(capacity).append(",")
                            .append(MAX_WEIGHT_RANGE).append(",");

                    for (Produs item : items) {
                        sb.append(item.weight).append(":").append(item.value).append("|");
                    }

                    if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '|') {
                        sb.setLength(sb.length() - 1);
                    }

                    sb.append("\n");
                    writer.write(sb.toString());

                    testID++;
                }

                System.out.println("Generat setul pentru N = " + n);

                int nextN = (int) (n * 1.18) + 1;

                if (nextN <= n) nextN = n + 1;

                n = nextN;
                stepsCount++;
            }

            System.out.println("S-au generat " + testID + " teste in total.");
            System.out.println("Ultimul N a fost: " + (n > 10000 ? "Limitat la 10000" : n));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Generator gen = new Generator(42);
        gen.generateProgressiveTestsCSV("../tests/teste_progresive.csv", 60);
    }
}

