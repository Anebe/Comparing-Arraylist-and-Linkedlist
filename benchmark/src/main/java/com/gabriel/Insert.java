package com.gabriel;
import java.util.List;

public class Insert {

    public static long atBeginning(List<Integer> list, int size, int iterations) {
        long totalTime = 0;
        for (int i = 0; i < iterations; i++) {
            prepareList(list, size);
            System.gc(); // Tenta limpar a memória antes de medir

            long start = System.nanoTime();
            list.add(0, -1);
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
            list.add(middle, -1);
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
            list.add(-1); // add sem índice insere no final
            long end = System.nanoTime();

            totalTime += (end - start);
        }
        return totalTime / iterations;
    }

    // Método utilitário para resetar o cenário a cada iteração
    private static void prepareList(List<Integer> list, int size) {
        list.clear();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
    }
}