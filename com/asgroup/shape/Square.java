package com.asgroup.shape;

public class Square {

    private double side;

    public Square(double side){
        this.side = side;
    }

    public void area(){
        System.out.println("Area of Square is : "+side*side);
    }

    
}
