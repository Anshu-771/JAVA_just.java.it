package chapter8;

class Employee {
    double salary;
    String name;

    public void getSalary() {
        System.out.println("The salary is : " + salary);
    }

    public void getName() {
        System.out.println("The name is : " + name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class p1 {

    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setName("Anshu");
        e1.setSalary(40000);
        e1.getName();
        e1.getSalary();
    }
}
