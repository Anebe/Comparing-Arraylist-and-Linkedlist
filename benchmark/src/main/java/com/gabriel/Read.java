package com.gabriel;
import java.util.List;

public class Read {

    public static long atBeginning(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        prepareList(list, size); // Leitura não altera tamanho, preparamos só uma vez

        for (int i = 0; i < iterations; i++) {
            System.gc();
            long start = System.nanoTime();
            list.get(0);
            long end = System.nanoTime();
            totalTime += (end - start);
        }
        return totalTime / iterations;
    }

    public static long atMiddle(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        prepareList(list, size);
        int middle = size / 2;

        for (int i = 0; i < iterations; i++) {
            System.gc();
            long start = System.nanoTime();
            list.get(middle);
            long end = System.nanoTime();
            totalTime += (end - start);
        }
        return totalTime / iterations;
    }

    public static long atEnd(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        prepareList(list, size);
        int lastIndex = size - 1;

        for (int i = 0; i < iterations; i++) {
            System.gc();
            long start = System.nanoTime();
            list.get(lastIndex);
            long end = System.nanoTime();
            totalTime += (end - start);
        }
        return totalTime / iterations;
    }

    private static void prepareList(List<Integer> list, int size) {
        list.clear();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
    }
}