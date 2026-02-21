package FreshStartProgramming;

import java.util.Scanner;

public class CountNumberofDigit {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any digit");
		
		s.close(); 
		
		int num = s.nextInt();
		
		//logic counting number of digit 
		
		int count = 0;
		
		
		while(num>0)
		{
			count++;
			num = num/10;
			
		}
		
		System.out.println(count);
	}

}
