package chapter6;

import java.util.Scanner;

public class p3 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number : ");
        int num[] = new int[5];
        float total=0;
        for (int f=0 ; f<num.length ; f++ ) {
            System.out.println("Enter the number : ");
            num[f] = sc.nextInt();
        }

        
        for (int i : num) {

            total += i;
            
        }
        System.out.println("Average is : "+ (double)total/num.length);

        // USE FLAG METHOD THAT IS BETTER THAN THIS METHOD
        // boolean flag = false;
        
        sc.close();
    }
    
}
