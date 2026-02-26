import java.util.Scanner;
class Incrementt
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	int num1=sc.nextInt();//reading from user 200
	int num2;
	num2=num1++;//200 inc and assign 
//num2=num1
//num1=num1+1

	System.out.println("num1   "+num1);//201
	System.out.println("num2  "+num2);//200
	}
}