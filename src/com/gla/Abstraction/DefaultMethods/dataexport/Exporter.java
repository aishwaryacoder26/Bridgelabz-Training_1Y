package com.gla.Interface.DefaultMethods.dataexport;

public interface Exporter {
    void exportToCSV();
    void exportToPDF();
    default void exportToJSON() {
        System.out.println("Exported data in JSON format (default method)");
    }
}