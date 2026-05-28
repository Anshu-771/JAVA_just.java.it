import java.util.Scanner;

public class C2 {


    int Length;
    int Breadth;
    double Area;


    void getdata() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Length : ");
        Length = sc.nextInt();
        System.out.println("Enter the Breadth : ");
        Breadth = sc.nextInt();
        sc.close();
    }

    void Compute()
    {
        Area =Length*Breadth;
        
    }

    void display()
    {
        System.out.println("the Area of Room is : "+Area);
    }

    public static void main(String[] args) {
        C2 c = new C2();
        c.getdata();
        c.Compute();
        c.display();
    }
    
}
