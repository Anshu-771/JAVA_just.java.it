package chapter1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p4 {
    
    public static void main(String[] args) 
    throws IOException{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the Kilometers : ");
        Integer km = Integer.parseInt(br.readLine());
        double miles = km/1.609;
        System.out.println(km + " Kilometers is equal to " + miles + " Miles.");

    
    }

}
