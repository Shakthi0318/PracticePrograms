package AllTheProgram;

public class TernaryOperatorLargest {

	public static void main(String[] args) {
		
		int a = 100;
		int b = 250;
		int c = 40;
		
		// a>b?a:b - output will be a 
		
		int largest = a>b?a:b;
	 int largest1= c>largest ? c:largest;
	  
	  System.out.println(largest1);

	}

}
