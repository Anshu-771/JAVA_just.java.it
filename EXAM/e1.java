/*

1. OOP Concepts (Unit I + II)
    Create a base class LibraryItem with:
    Attributes: id, title
    Method: displayDetails()
Derive two classes:
    Book (extra: author)
    Magazine (extra: issueNumber)
Demonstrate:
    Inheritance
    Method Overriding (displayDetails)
    Polymorphism (use parent reference to call child methods)
Use:
    Constructors (default + parameterized)
    this keyword
    Method Overloading

*/

abstract class LibraryItem{
    protected int id;
    protected String title;

    public LibraryItem(int id,String title){
        this.title = title;
        this.id = id;
    }
    abstract public void displayDetails();
}

class Book extends LibraryItem{
    String author;

    public Book(){
        super(-1, "Not-Define");
        this.author = "Not-Define";
    }

    public Book(int id,String title, String author){
        super(id, title);
        this.author = author;
    }

    @Override
    public void displayDetails(){
        System.out.println(id);
        System.out.println(title);
        System.out.println(author);
    }
}

class Magazine extends LibraryItem{
    int issueNumber;

    public Magazine(){
        super(-1, "Not-Define");
        this.issueNumber = -1;
    }
    public Magazine(int id, String title, int issueNumber){
        super(id, title);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayDetails(){
        System.out.println(id);
        System.out.println(title);
        System.out.println(issueNumber);
    }
}


public class e1{
    public static void main(String[] args) {
        LibraryItem l1 = new Book(12, "Maths", "RD sharma");
        LibraryItem l2 = new Book();
        LibraryItem l3 = new Magazine(34, "JAVA", 453);
        LibraryItem l4 = new Magazine();
        l1.displayDetails();
        l2.displayDetails();
        l3.displayDetails();
        l4.displayDetails();
    }
}