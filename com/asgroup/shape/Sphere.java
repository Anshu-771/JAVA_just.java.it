package com.asgroup.shape;

public class Sphere {
    private double radius;
    
    public Sphere(double radius){
        this.radius = radius;
    }

    public void area(){
        System.out.println("Area of Spere is : "+4*3.14*radius*radius);
    }
}
