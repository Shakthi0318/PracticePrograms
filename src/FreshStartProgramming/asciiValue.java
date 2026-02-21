package FreshStartProgramming;

import java.util.Scanner;

public class asciiValue {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the character");
		
	char c = s.nextLine().charAt(0);
	
	//logic for ascii value
	
	int asc = (int)c;
	
	System.out.println(asc);
		

	}

}
