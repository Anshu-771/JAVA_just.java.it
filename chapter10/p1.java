package chapter10;

class Circle {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    void area() {
        System.out.println("The Area is : " + Math.PI * radius * radius);
    }

    void volume() {
        System.out.println("The volume is : " + Math.PI * radius * radius);
    }
}

class Cylinder extends Circle {
    int height;

    Cylinder(int radius, int height) {
        super(radius);
        this.height = height;
    }

    void area() {
        System.out.println("The Area is : " + 2 * Math.PI * radius * height + 2 * Math.PI * radius * radius);
    }

    void volume() {
        System.out.println("The volume is : " + Math.PI * radius * radius * height);
    }

}

public class p1 {
    public static void main(String[] args) {
        Cylinder c = new Cylinder(5, 10);
        c.area();
        c.volume();
    }
}
