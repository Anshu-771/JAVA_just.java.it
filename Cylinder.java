package com.asgroup.shape;

public class Cylinder {

    private double radius;
    private double height;

    public Cylinder(double radius, double height){
        this.radius = radius;
        this.height = height;
    }

    public void area(){
        System.out.println("Area of Cylinder is : "+2*3.14*radius*(radius+height));
    }

}

