package com.asgroup.shape;


public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length , double width){
        this.length = length;
        this.width = width;
    }

    public void area(){
        System.out.println("Area of Rectangle is : "+length*width);
    }

}
