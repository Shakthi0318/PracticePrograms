package FreshStartProgramming;

import java.util.Scanner;

public class capitaliseTheFirstLetter {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the statement");
		
		String stm = s.nextLine();
		
		String [] words = stm.split(" ");
		
		String finalStatement = " ";
		
		//Logic
		
		for(String a:words)
		{
			char[] ca = a.toCharArray();
			
			char firstCh = ca[0];
			
	String firstcharacter = String.valueOf(firstCh).toUpperCase();
			
	String capitailzedword = firstcharacter;
	
			for(int i=1; i<ca.length;i++)
			{
				capitailzedword = capitailzedword+ ca[i];
			}
			
			finalStatement = finalStatement + capitailzedword+" ";
		}
		
	
		System.out.println(finalStatement);
	}

}
