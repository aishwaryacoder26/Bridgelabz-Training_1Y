package com.gla.Interface.DefaultMethods.dataexport;

public class ReportModule implements Exporter {
    @Override
    public void exportToCSV() { System.out.println("Exported data in CSV format"); }
    @Override
    public void exportToPDF() { System.out.println("Exported data in PDF format"); }
}