package chapter3;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;



public class p4 {
    
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter the String : ");
        String sr = br.readLine();

        if(sr.contains("   ") || sr.contains("  "))
        {
            System.out.println("the String having More than one space!!");
        }
        else
        {
            System.out.println("The String is GOOD..");
        }
        
    }

}
