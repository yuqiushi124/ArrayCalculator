package com.example.myapplication;

public class RectExample {
    private double width;
    private double height;

    public RectExample(double width, double height){
        this.width = width;
        this.height = height;
    }

    public double getArea(){
        return this.width * this.height;
    }

    public double getLength(){
        return 2*(this.width + this.height);
    }
}
