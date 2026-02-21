package FreshStartProgramming;

public class maxAndMinNumberinArray {

	public static void main(String[] args) {
		
		int [] a = {0,1,5,9,12,33,23,7,4,3};
		
		int max = a[0];
		int min = a[0];
		
		for(int i=0;i<a.length;i++)
		{
			if(max<a[i]) {
				max =a[i];
			}
			if(min > a[i]) {
				min = a[i];
			}
		}
		System.out.println(max);
		System.out.println(min);
	}

}
