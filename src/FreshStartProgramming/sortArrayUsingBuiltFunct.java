package FreshStartProgramming;

import java.lang.reflect.Array;
import java.util.Arrays;

public class sortArrayUsingBuiltFunct {

	public static void main(String[] args) {
		
		int [] a = {1,4,5,2,8,9,5};
		
		System.out.println(Arrays.toString(a));
		
		
		Arrays.parallelSort(a);
		
		System.out.println(Arrays.toString(a));
		
	}

}
