package com.gla.Inheritance.delegation;

public class Camera {
    private int megapixels;

    public Camera(int megapixels) {
        this.megapixels = megapixels;
    }

    public void takePhoto() {
        System.out.println("Taking photo with " + megapixels + "MP camera");
    }
}