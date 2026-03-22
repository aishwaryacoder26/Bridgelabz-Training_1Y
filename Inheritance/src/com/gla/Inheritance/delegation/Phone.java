package com.gla.Inheritance.delegation;

public class Phone extends Gadget {
    private String os;
    private Camera camera;
    public Phone(String name, String os, int cameraMP) {
        super(name);
        this.os = os;
        this.camera = new Camera(cameraMP);
    }

    @Override
    public void start() {
        System.out.println(name + " is starting with OS: " + os);
    }

    public void takePhoto() {
        camera.takePhoto();
    }
}