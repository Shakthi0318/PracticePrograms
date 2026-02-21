package FreshStartProgramming;

import java.util.Scanner;

public class cmpreTwoNumber {

	public static void main(String[] args) {
	
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the first number");
		
		int firstnumber =  s.nextInt();
		
		System.out.println("Enter the second number ");
		
		int secondnumber = s.nextInt();
		
		//comparin
		
		if(firstnumber > secondnumber)
		{
			System.out.println(firstnumber+"is greater than"+secondnumber);
		
					
		}else if(firstnumber<secondnumber)
		{
			System.out.println(firstnumber+"is less than"+secondnumber);
		}else if(firstnumber==secondnumber)
		{
			System.out.println(firstnumber+"is equal"+secondnumber);
		}

	}

}
