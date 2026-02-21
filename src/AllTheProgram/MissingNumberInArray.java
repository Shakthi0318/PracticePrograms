package AllTheProgram;

public class MissingNumberInArray {

	public static void main(String[] args) {

		int a[] = {1,2,3,5};
		
		// find sum of element of array //1+2+4+5
		// find sum of range //1+2+3+4+5
		//sum1-sum2 = missinng numbers.
		
		int sum1 = 0;
		
		for (int i=0; i<a.length; i++ )
		{
			sum1=sum1+a[i];
		}
		
		System.out.println(sum1);
		
		int sum2=0;
		for (int i=1;i<=5;i++)
		{
			sum2=sum2+i;
		}
		System.out.println(sum2);

		int n= sum2-sum1;
		
		System.out.println("missing number is:" +n);
	}

}
