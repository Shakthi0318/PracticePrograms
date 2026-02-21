package FreshStartProgramming;

import java.util.Scanner;

public class CountDigitNumberSolution2 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any digit");
		
		int num = s.nextInt();
		
		s.close();
		int sumOfDigit = 0;
		
		while(num>0)
		{
			int reminder = num % 10;
			
			sumOfDigit = sumOfDigit + reminder;
			
			num = num /10;
			
		}
		 
		System.out.println(sumOfDigit);
	}

}
