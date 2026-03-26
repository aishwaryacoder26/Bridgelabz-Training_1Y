package com.gla.Interface.DefaultMethods.dataexport;

public class DataExportTest {
    public static void main(String[] args) {
        Exporter report = new ReportModule();

        report.exportToCSV();
        report.exportToPDF();
        report.exportToJSON();
    }
}