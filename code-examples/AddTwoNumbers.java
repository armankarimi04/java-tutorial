// Program to Add two Numbers
import java.util.Scanner;

public class AddTwoNumbers {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the 1st Numbers:");
		int num1=sc.nextInt();

		System.out.println("Enter the 2nd Numbers:");
		int num2=sc.nextInt();

		int sum=num1 + num2;
		
		sc.close();

		System.out.println("Sum= "+ sum);
	}
}