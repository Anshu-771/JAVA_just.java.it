import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class YTp1 {
   
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a marks for Subject 1 : ");
        int a1 = Integer.parseInt(br.readLine());
        System.out.println("Enter a marks for Subject 2 : " );
        int a2 = Integer.parseInt(br.readLine());
        System.out.println("Enter a marks for Subject 3 : " );
        int a3 = Integer.parseInt(br.readLine());
        System.out.println("Enter a marks for Subject 4 : " );
        int a4 = Integer.parseInt(br.readLine());
        System.out.println("Enter a marks for Subject 5 : " );
        int a5 = Integer.parseInt(br.readLine());


        System.out.println("total Percentage is : " + (a1+a2+a3+a4+a5)/5 + "%");

    }

}
