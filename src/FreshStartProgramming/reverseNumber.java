package FreshStartProgramming;

import java.util.Scanner;

public class reverseNumber {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any number");
		
		int num = s.nextInt();

		
		int reverseNumber = 0;
		
		while(num>0)
		{
			 int reminder = num % 10;
			 
			 reverseNumber = (reverseNumber * 10) + reminder;
			 
			 num = num /10;
		}
		
		System.out.println(reverseNumber);
		
		
	}

}
