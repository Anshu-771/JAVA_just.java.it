import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class C1 {
    

    int num;
    String name,job = new String();
    double salary;
    double bonus;
    double total;


    void getdata() throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the Employee Number : ");
        num = Integer.parseInt(br.readLine());
        System.out.println("Enter the Employee Name : ");
        name = br.readLine();
        System.out.println("Enter the Employee Job : ");
        job = br.readLine();
        System.out.println("Enter the Employee Salary : ");
        salary = Double.parseDouble(br.readLine());
    }

    void compute()
    {
        if(job.equalsIgnoreCase("manager"))
        {
            bonus = salary*30/100;
            total = salary + bonus;
        }
        else if(job.equalsIgnoreCase("analyst"))
        {
            bonus = salary*20/100;
            total = salary + bonus;
        }
        else
        {
            bonus = salary*10/100;
            total = salary + bonus;
        }
    }

    void display()
    {
        System.out.println("Employee Number : "+ num);
        System.out.println("Employee Name : "+ name);
        System.out.println("Employee Job : "+ job);
        System.out.println("Employee Salary : "+ salary);
        System.out.println("Employee Bonus : "+ bonus);
        System.out.println("Employee Total Salary : "+ total);
    }

}

void main() throws IOException
{
    C1 p1 = new C1();
    p1.getdata();
    p1.compute();
    p1.display();

}