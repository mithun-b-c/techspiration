import java.util.Scanner;

class Ques21
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);

System.out.print("Enter your salary");
int salary = sc.nextInt();

String res = (salary>=50000) ? "High salary" : "low salary";

System.out.println(res);
}
}

