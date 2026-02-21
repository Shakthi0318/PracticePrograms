package FreshStartProgramming;

import java.util.Scanner;

public class factorAndCounttheFacotr {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the factor");
		
		int num = s.nextInt();
		
		int count =0;
		
		//logic for finding the factors for  given number
		
		for(int i=1;i<=num;i++)
			
		{
			if(num%i==0)
			{
				System.out.print(i+" ");
				count++;
			}
		}
		System.out.println();
		System.out.println("the number of factors are:"+count);
	}

}
