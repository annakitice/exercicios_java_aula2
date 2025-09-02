package com.academiadev.util;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

public class GenericCsvExporter {

    /**
     * Exporta uma lista de objetos para CSV.
     *
     * @param data      lista de objetos
     * @param filePath  caminho do arquivo CSV a ser gerado
     */
    public static <T> void exportToCsv(List<T> data, String filePath) {
        if (data == null || data.isEmpty()) {
            System.out.println("Nenhum dado para exportar.");
            return;
        }

        try (FileWriter writer = new FileWriter(filePath)) {
            Class<?> clazz = data.get(0).getClass();
            Field[] fields = clazz.getDeclaredFields();

            for (int i = 0; i < fields.length; i++) {
                fields[i].setAccessible(true);
                writer.append(fields[i].getName());
                if (i < fields.length - 1) {
                    writer.append(";");
                }
            }
            writer.append("\n");

            for (T obj : data) {
                for (int i = 0; i < fields.length; i++) {
                    fields[i].setAccessible(true);
                    Object value = fields[i].get(obj);
                    writer.append(value != null ? value.toString() : "");
                    if (i < fields.length - 1) {
                        writer.append(";");
                    }
                }
                writer.append("\n");
            }

            System.out.println("Arquivo CSV gerado em: " + filePath);
        } catch (IOException | IllegalAccessException e) {
            System.err.println("Erro ao exportar CSV: " + e.getMessage());
        }
    }
}
