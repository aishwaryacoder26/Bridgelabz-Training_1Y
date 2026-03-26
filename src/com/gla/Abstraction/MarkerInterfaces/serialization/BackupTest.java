package com.gla.Interface.MarkerInterfaces.serialization;

public class BackupTest {
    public static void main(String[] args) {
        UserData user = new UserData("Aishwarya");
        TempData temp = new TempData();

        BackupProcessor.processBackup(user);
        BackupProcessor.processBackup(temp);
    }
}