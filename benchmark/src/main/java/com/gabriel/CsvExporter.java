package com.gabriel;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class CsvExporter {
    private final PrintWriter writer;

    public CsvExporter(String filename) throws IOException {
        writer = new PrintWriter(new FileWriter(filename));
        // Cabeçalho atualizado para suportar múltiplas operações
        writer.println("Operation,Position,Size,TimeArrayList,TimeLinkedList");
    }

    public void writeRecord(String operation, String position, int size, long timeArray, long timeLinked) {
        writer.println(operation + "," + position + "," + size + "," + timeArray + "," + timeLinked);
    }

    public void close() {
        if (writer != null) {
            writer.close();
        }
    }
}
