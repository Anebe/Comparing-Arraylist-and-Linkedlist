package com.gabriel;
import java.util.ArrayList;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        int startSize = 10000;
        int maxSize =   100000;
        int step =      10000;
        int iterations = 50;

        System.out.println("Starting benchmark...");

        try {
            CsvExporter exporter = new CsvExporter("benchmark_results.csv");

            for (int size = startSize; size <= maxSize; size += step) {
                System.out.println("Testing size: " + size);

                // --- INSERT ---
                long arrTime = Insert.atBeginning(new ArrayList<>(), size, iterations);
                long linTime = Insert.atBeginning(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Insert", "Beginning", size, arrTime, linTime);

                arrTime = Insert.atMiddle(new ArrayList<>(), size, iterations);
                linTime = Insert.atMiddle(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Insert", "Middle", size, arrTime, linTime);

                arrTime = Insert.atEnd(new ArrayList<>(), size, iterations);
                linTime = Insert.atEnd(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Insert", "End", size, arrTime, linTime);

                // --- READ ---
                arrTime = Read.atBeginning(new ArrayList<>(), size, iterations);
                linTime = Read.atBeginning(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Read", "Beginning", size, arrTime, linTime);

                arrTime = Read.atMiddle(new ArrayList<>(), size, iterations);
                linTime = Read.atMiddle(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Read", "Middle", size, arrTime, linTime);

                arrTime = Read.atEnd(new ArrayList<>(), size, iterations);
                linTime = Read.atEnd(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Read", "End", size, arrTime, linTime);

                // --- DELETE ---
                arrTime = Delete.atBeginning(new ArrayList<>(), size, iterations);
                linTime = Delete.atBeginning(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Delete", "Beginning", size, arrTime, linTime);

                arrTime = Delete.atMiddle(new ArrayList<>(), size, iterations);
                linTime = Delete.atMiddle(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Delete", "Middle", size, arrTime, linTime);

                arrTime = Delete.atEnd(new ArrayList<>(), size, iterations);
                linTime = Delete.atEnd(new LinkedList<>(), size, iterations);
                exporter.writeRecord("Delete", "End", size, arrTime, linTime);
            }

            exporter.close();
            System.out.println("Benchmark finished! Check benchmark_results.csv");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}