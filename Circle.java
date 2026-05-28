package com.asgroup.shape;


public class Circle {
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    public void area(){
        System.out.println("Area of Circle is : "+(3.14*radius*radius));
    }

}
