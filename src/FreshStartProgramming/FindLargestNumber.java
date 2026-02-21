package FreshStartProgramming;

import java.util.Scanner;

public class FindLargestNumber {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the first numnber");
		
		int a = s.nextInt();
		
		System.out.println("Enter the second number");
		
		int b = s.nextInt();
		
		System.out.println("Enter the third number");
		
		int c= s.nextInt();
		
		if(a>b && a>c)
		{
			System.out.println(a+ "is largest");
			
		}else if(b>c)
			{
				System.out.println(b+ " is largest");
			}else
			{
				System.out.println(c+ "is largest");
			}
		}		

	}
