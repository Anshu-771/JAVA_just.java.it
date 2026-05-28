package chapter4;

import java.util.Scanner;

public class p4 {


    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number between 1 to 7 : ");
        int m = sc.nextInt();

        switch (m) {
            case 1:m=1;
                System.out.println("Monday");
                break;
            case 2:m=2;
                System.out.println("Tuesday");
                break;
            case 3:m=3;
                System.out.println("Wednesday");
                break;
            case 4:m=4;
                System.out.println("Thursday");
                break;
            case 5:m=5;
                System.out.println("Friday");
                break;
            case 6:m=6;
                System.out.println("Saturday");
                break;
            case 7:m=7;
                System.out.println("Sunday");
                break;
            default:System.out.println("Invalid Input");
                break;
        }
        sc.close();

    }
    
}
