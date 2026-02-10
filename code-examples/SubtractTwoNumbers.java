// Program to Subtract two Numbers
import java.util.Scanner;

public class SubtractTwoNumbers{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the 1st Numbers:");
		int num1=sc.nextInt();
		
		System.out.println("Enter the 2nd Numbers:");
		int num2=sc.nextInt();

		sc.close();

		int difference= num1 - num2;
		System.out.println("Difference= "+ difference);
	}
}