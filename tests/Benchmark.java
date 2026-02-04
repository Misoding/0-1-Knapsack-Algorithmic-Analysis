package tests;

import knapsack.Backrack_Method;
import knapsack.DP_Method;
import knapsack.Greedy_Method;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Benchmark {

    public static void main(String[] args) {
        String inputFile = "../tests/teste_progresive.csv";
        String outputFile = "../tests/rezultate_progresive.csv";

        Backrack_Method backSolver = new Backrack_Method();
        DP_Method dpMethod = new DP_Method();
        Greedy_Method greedyMethod = new Greedy_Method();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {

            String line = br.readLine();

            writer.println("TestID,Type,N,Capacity,Time_Back(ms),Time_DP(ms),Time_Greedy(ms),Val_Opt,Val_Greedy,Error(%)");

            int processedCount = 0;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length < 6) continue;

                String id = parts[0];
                String type = parts[1];
                int n = Integer.parseInt(parts[2]);
                int capacity = Integer.parseInt(parts[3]);
                String itemsStr = parts[5];

                int[] w = new int[n];
                int[] v = new int[n];

                if (!itemsStr.isEmpty()) {
                    String[] itemPairs = itemsStr.split("\\|");
                    for (int i = 0; i < n; i++) {
                        String[] pair = itemPairs[i].split(":");
                        w[i] = Integer.parseInt(pair[0]);
                        v[i] = Integer.parseInt(pair[1]);
                    }
                }

                System.out.print("Test " + id + " (" + type + ", N=" + n + ")... ");
                double tBack = 0;
                long valBack = -1;
                boolean runBack = (n <= 27);

                if (runBack) {
                    long start = System.nanoTime();
                    valBack = backSolver.solve(capacity, w, v);
                    tBack = (System.nanoTime() - start) / 1e6;
                }

                double tDP = 0;
                long valDP = -1;
                long operationsEstimate = (long)n * capacity;

                boolean runDP = (operationsEstimate < 200_000_000L);

                if (runDP) {
                    long start = System.nanoTime();
                    valDP = dpMethod.solve(capacity, w, v);
                    tDP = (System.nanoTime() - start) / 1e6;
                }

                long start = System.nanoTime();
                long valGreedy = greedyMethod.solve(capacity, w, v);
                double tGreedy = (System.nanoTime() - start) / 1e6;

                double error = 0;
                long optimal = (valDP != -1) ? valDP : ((valBack != -1) ? valBack : -1);

                if (optimal != -1 && optimal != 0) {
                    error = (double)(optimal - valGreedy) / optimal * 100;
                } else if (optimal == -1) {
                    error = -1;
                }
                String sBack = runBack ? String.format("%.4f", tBack) : "-";
                String sDP = runDP ? String.format("%.4f", tDP) : "-";
                String sGreedy = String.format("%.4f", tGreedy);
                String sOpt = (optimal != -1) ? String.valueOf(optimal) : "-";

                String sErr = (error != -1) ? String.format("%.2f", error) : "-";

                writer.printf("%s,%s,%d,%d,%s,%s,%s,%s,%d,%s%n",
                        id, type, n, capacity, sBack, sDP, sGreedy, sOpt, valGreedy, sErr);

                processedCount++;
            }

            System.out.println("Procesare finalizata" + processedCount + " teste procesate. ---");
            System.out.println("Rezultatele in '" + outputFile + "'");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}