package AllTheProgram;

import java.util.Scanner;

public class LargestNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter First Number");
		int a = s.nextInt();
		System.out.println("Enter Second Number");
		int b = s.nextInt();
		System.out.println("Enter Third Number");
		int c = s.nextInt();
		
		if(a>b && a > c)
		{
			System.out.println("a is largest number" +a);
		}else if(b>a && b>c) {
			System.out.println("b is largest number" +b);
		}else
		{
			System.out.println("c is largest"+c);
		}

	}

}
