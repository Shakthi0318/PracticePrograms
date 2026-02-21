package FreshStartProgramming;

import java.util.Scanner;

public class evenOrOdd {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the number");
		
		int a = s.nextInt();
		
		if(a % 2 == 0)
		{
			System.out.println(a+"is even number");
		}
		else if(a% 2 == 1)
		
		{
			System.out.println(a+"is odd number");
		}
	}

}
