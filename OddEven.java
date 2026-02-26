import java.util.Scanner;

class OddEven
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a Number");
int number = sc.nextInt();

String res = (number%2==0) ? "number is even" : "number is odd";
System.out.print(res);
}
}