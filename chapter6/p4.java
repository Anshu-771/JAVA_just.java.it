package chapter6;

import java.util.Scanner;

public class p4 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number : ");
        int m1[][] = new int[2][3];
        int m2[][] = new int[2][3];
        int m3[][] = new int[2][3];


        for (int f=0 ; f<2 ; f++ ) {
            for ( int g=0 ; g<3 ; g++){

                System.out.println("(M1) Enter the number : ");
                m1[f][g] = sc.nextInt();

            }
            
        }

        for (int f=0 ; f<2 ; f++ ) {
            for ( int g=0 ; g<3 ; g++){

                System.out.println("(M2) Enter the number : ");
                m2[f][g] = sc.nextInt();

            }
            
        }

        System.out.println("(M1)+(M2) Computation : ");
        for (int f=0 ; f<2 ; f++ ) {
            for ( int g=0 ; g<3 ; g++){

                
                m3[f][g] = m1[f][g] + m2[f][g];

            }
            
        }

        System.out.println("(M3) Display : ");
        for (int f=0 ; f<2 ; f++ ) {
            for ( int g=0 ; g<3 ; g++){

               
                System.out.print(m3[f][g] + " ");

            }
            System.out.println();
            
        }
        
        

        
        
        sc.close();
    }
    
}
