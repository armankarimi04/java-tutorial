// Program to Divide two Numbers
import java.util.Scanner;

public class DivideTwoNumbers{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the 1st Number");
		double num1=sc.nextDouble();

		System.out.println("Enter the 2nd Number");
		double num2=sc.nextDouble();

		sc.close();

		double result=num1/num2;
		System.out.println("Result= "+result);
	}
}
