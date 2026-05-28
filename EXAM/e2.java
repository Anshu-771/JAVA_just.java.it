// call by referance

class Call{
    int a;
    int b;
    
    public Call(int a, int b){
        this.a = a;
        this.b = b;
    }

    public void Calling(){
        int temp = a;
        a = b;
        b = temp;
    }

    public void Display(){
        System.out.println(a);
        System.out.println(b);
    }
}

public class e2 {

    public static void Calling(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }
    public static void main(String[] args) {
    //call by referance
    Call c1 = new Call(12, 13);
    c1.Display();
    c1.Calling();
    c1.Display();

    //call by value
    int c= 12, d= 10;
    System.out.println(c);
    System.out.println(d);
    Calling(c, d);
    System.out.println(c);
    System.out.println(d);
    }
}
