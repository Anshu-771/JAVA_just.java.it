package chapter6;

import java.util.Scanner;

public class p2 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number : ");
        int num[] = new int[5];
        int find;
        for (int f=0 ; f<num.length ; f++ ) {
            System.out.println("Enter the number : ");
            num[f] = sc.nextInt();
        }
        System.out.println("Which Number you want to find in array : ");
        find = sc.nextInt();
        
        for (int i : num) {

            if(i == find){
                System.out.println("Number is Founded in array");
            }
            
        }

        // USE FLAG METHOD THAT IS BETTER THAN THIS METHOD
        // boolean flag = false;
        
        sc.close();
    }
    
}
