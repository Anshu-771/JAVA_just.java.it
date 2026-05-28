package chapter4;

import java.util.Scanner;

public class p6 {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Salary : ");
        String url = sc.next();

        if(url.toLowerCase().contains(".com"))
        {
            System.out.println("Commercial Website");
        }
        else if(url.toLowerCase().contains(".org"))
        {
            System.out.println("Organizational Website");
        }
        else if(url.toLowerCase().contains(".in"))
        {
          System.out.println("Indian Website");
        }
        else
        {
            System.out.println("Unknown Website");
        }

        
        sc.close();
    }
}
