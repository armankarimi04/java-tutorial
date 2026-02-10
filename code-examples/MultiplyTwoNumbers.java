// Program to Multiply two Numbers
import java.util.Scanner;

public class MultiplyTwoNumbers{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the 1st Number");
		int num1=sc.nextInt();

		System.out.println("Enter the 2nd Number");
		int num2=sc.nextInt();

		sc.close();

		int product= num1 * num2;
		System.out.println("Product of two number= "+ product);
	}
}

