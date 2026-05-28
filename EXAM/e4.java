import java.util.Scanner;

public class e4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the id : ");
        int id = sc.nextInt();
        System.out.println("Enter the Name : ");
        String name = sc.next();
        System.out.println("Details --> "+id +" , "+name);
        sc.close();
    }
}
