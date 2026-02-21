package FreshStartProgramming;

import java.util.Scanner;

public class OddandEvenDigit {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any digit");
		
		int num = s.nextInt();
		
		s.close();
		int evenCount  = 0;
		int oddCount = 0;
		
		while(num > 0)
		{
			int reminder = num % 10;
			
			if(reminder % 2 == 0)
			{
				evenCount++;
			}else {
				oddCount++;
			}
			
			num = num / 10;
		}
		System.out.println(evenCount);
		System.out.println(oddCount);
	}

}
