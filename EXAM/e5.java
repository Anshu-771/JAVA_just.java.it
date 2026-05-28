// code To solve oops concept
abstract class Person{
    protected String name;
    abstract void Display();
}
class Employees extends Person{
    private int id;
    public Employees(){
        this(-1,"Guest");
    }
    public Employees(int id , String name){
        this.id = id;
        this.name = name;
    }
    public void Display(){
        System.out.println(id);
        System.out.println(name);
    }

}

public class e5 {
    public static void main(String[] args) {
        Employees e1 = new Employees(1, "Anshu");
        e1.Display();
    }
}
