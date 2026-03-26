package com.gla.Interface.MarkerInterfaces.serialization;

public class UserData implements BackupSerializable {
    String name;

    public UserData(String name) {
        this.name = name;
    }
}