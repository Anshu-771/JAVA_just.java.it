package chapter6;

import java.util.Scanner;

public class p1 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number : ");
        float num[] = new float[5];
        float sum = 0;
        for (float f : num) {

            System.out.println("Enter the number : ");
            f = sc.nextFloat();
            sum += f;
            
        }
        System.out.println("Sum is : "+ sum);
        sc.close();
    }
    
}
