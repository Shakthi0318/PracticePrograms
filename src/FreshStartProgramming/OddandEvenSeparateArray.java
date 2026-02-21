package FreshStartProgramming;

public class OddandEvenSeparateArray {

	public static void main(String[] args) {
		
		int [] a = {6,1,2,4,7,5,9};
		
		System.out.println("These are even number available in the array");
		
		for(int e:a)
		{
			if(e%2==0)
			{
				System.out.print(e+ " ");
			}
		}
		
		System.out.println();
		
		System.out.println("These are odd number in the array");
		
		for(int e : a)
		{
			if(e%2 != 0)
			{
				System.out.print(e+  " ");
			}
		}
	}

}
