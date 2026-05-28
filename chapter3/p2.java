package chapter3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p2 {

    public static void main(String[] args) throws IOException{
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter the String : ");
        String sr =br.readLine();
        

        sr.replace(" ", "_");
        System.out.println("The String is : "+ sr.replace(" ", "_"));

    }
    
}
