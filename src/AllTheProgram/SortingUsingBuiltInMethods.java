package AllTheProgram;

import java.util.Arrays;
import java.util.Collections;

public class SortingUsingBuiltInMethods {

	public static void main(String[] args) {
		Integer a [] = {30,50,60,20,10};
		 
		 System.out.println("Arrays before sorting" +Arrays.toString(a));
		 
	//	 Arrays.parallelSort(a);
		 
	//	 Arrays.sort(a);
		 
		 // Descending order or Reversing the array
		 
		 Arrays.sort(a,Collections.reverseOrder());
		
		 
		 
		 System.out.println("Arrays After sorting" +Arrays.toString(a));

	}

}
