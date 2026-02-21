package FreshStartProgramming;

import java.util.Scanner;

public class SearchforNumberinArray {

	public static void main(String[] args) {

		int [] a = {8,1,9,12,33,23,7,4,3};
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the number to search");
		
		int search = s.nextInt();
		
		boolean found = false;
		
		for(int i=0; i<a.length;i++)
		{
			if(search == a[i])
			{
				found = true;
				System.out.println(search+" " +i);
				
				break;
			}
		}
			
		if(!found) {
			System.out.println("not found"+search);
		}
		

	}

}
