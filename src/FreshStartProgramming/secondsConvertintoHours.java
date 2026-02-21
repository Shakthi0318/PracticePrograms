package FreshStartProgramming;

import java.util.Scanner;

public class secondsConvertintoHours {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter any number of seconds");
		
		int sec=s.nextInt();
		
		//Logic for calculating hours minutes and seconds
		
		
		int min = sec/60;
		int remsec = sec%60;
		
		int hours = min/60;
		int remhour = min%60;
		
		System.out.println(hours+":"+remsec);

	}

}
