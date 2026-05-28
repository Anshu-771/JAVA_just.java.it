
import com.asgroup.shape.Circle;
import com.asgroup.shape.Cylinder;
import com.asgroup.shape.Rectangle; 
import com.asgroup.shape.Sphere;
import com.asgroup.shape.Square;

public class s1{
    public static void main(String[] args) {
        
        // Creating shapes Object
        Rectangle obj1 = new Rectangle(12, 8);
        Circle obj2 = new Circle(6);
        Square obj3 = new Square(5);
        Cylinder obj4 = new Cylinder(2, 4);
        Sphere obj5 = new Sphere(2);


        //Displaying areas of shapes
        obj1.area();
        obj2.area();
        obj3.area();
        obj4.area();
        obj5.area();

    }
}
