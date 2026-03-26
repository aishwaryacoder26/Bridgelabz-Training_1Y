package com.gla.Interface.StaticMethods.dateutil;

import java.util.Date;

public class DateTest {
    public static void main(String[] args) {
        Date now = new Date();

        System.out.println("Default format: " + DateUtils.formatDate(now, "dd/MM/yyyy"));
        System.out.println("US format: " + DateUtils.formatDate(now, "MM-dd-yyyy"));
        System.out.println("Full date/time: " + DateUtils.formatDate(now, "EEEE, MMMM dd, yyyy HH:mm:ss"));
    }
}