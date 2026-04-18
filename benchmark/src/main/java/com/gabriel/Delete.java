package com.gabriel;

import java.util.List;

public class Delete {

    public static long atBeginning(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        for (int i = 0; i < iterations; i++) {
            prepareList(list, size); // Delete altera o tamanho, precisamos resetar
            System.gc();

            long start = System.nanoTime();
            list.remove(0);
            long end = System.nanoTime();

            totalTime += (end - start);
        }
        return totalTime / iterations;
    }

    public static long atMiddle(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        for (int i = 0; i < iterations; i++) {
            prepareList(list, size);
            int middle = list.size() / 2;
            System.gc();

            long start = System.nanoTime();
            list.remove(middle);
            long end = System.nanoTime();

            totalTime += (end - start);
        }
        return totalTime / iterations;
    }

    public static long atEnd(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        for (int i = 0; i < iterations; i++) {
            prepareList(list, size);
            System.gc();

            long start = System.nanoTime();
            list.remove(list.size() - 1);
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