import java.text.DecimalFormat;
import java.util.Scanner;

public class C3 {

    int num;
    String name;
    int intllmt[] = new int[3];
    int Total;
    Double avg;
    
    
    void getdata()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        num = sc.nextInt();
        System.out.println("Enter the name : ");
        name = sc.next();
        for(int i = 0; i<3 ; i++ )
        {
            System.out.println("Enter the Amount of Installment No. " +(i+1)+ " : ");
            intllmt[i]=sc.nextInt();
        }
        sc.close();
    }

    void compute()
    {
        for(int i = 0; i<3 ; i++ )
        {
            Total += intllmt[i];
        }
        avg = (double)Total/3;
    }

    void display()
    {
        System.out.println("number : "+num);
        System.out.println("name : "+name);
        System.out.println("total installment : "+Total);
        System.out.println("average installment : "+ new DecimalFormat("#.00").format(avg));
    }

    public static void main(String[] args) {
        C3 c =new C3();
        c.getdata();
        c.compute();
        c.display();
    }
    
}
