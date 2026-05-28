// If you want to clear Interface question in exam write this programme...

interface Printable{
    void printDetail();
}

class Employee implements Printable{
    private int id;
    private String name;

    public Employee(int id, String name){
        this.id = id;
        this.name = name;
    }

    public void printDetail(){
        System.out.println("Employee Detail-------------");
        System.out.println(id);
        System.out.println(name);
    }

}

class Student implements Printable{
    private int id;
    private String name;

    public Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    public void printDetail(){
        System.out.println("Student Detail-------------");
        System.out.println(id);
        System.out.println(name);
    }

}


public class e6 {
    public static void main(String[] args) {
        Printable p1 = new Student(1, "Anshu");
        Printable p2 = new Employee(2, "Aman");
        p1.printDetail();
        p2.printDetail();
    }
}
