package AllTheProgram;

import java.util.Arrays;

public class ArrayEquals {

	public static void main(String[] args) {
		
		int a1[] = {1,2,3,4,5};
		int a2[] = {1,2,3,4,5,6};
		
		boolean s= Arrays.equals(a1,a2);
		
		if(s==true)
		{
			System.out.println("Arrays are equal");
		}else {
			System.out.println("Arrays are not equal");
		}
	}

}
