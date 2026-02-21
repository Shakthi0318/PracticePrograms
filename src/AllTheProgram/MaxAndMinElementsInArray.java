package AllTheProgram;

public class MaxAndMinElementsInArray {

	public static void main(String[] args) {
		
		int a[] = {50,300,40,20,60};
		
		int max = a[0];
		
		for(int i=1; i < a.length; i++)
		{
			if(a[i] > max)
			{
				max=a[i];
			}
		}
		System.out.println("Maximun number is:" +max);

	}

}
