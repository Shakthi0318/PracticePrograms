package AllTheProgram;

public class MissArr {

	public static void main(String[] args) {
		
		int a[] = {6,1,2,8,3,4,7,10,5};
		
		int sum1 = 0;
		
		for (int i=0; i<a.length;i++)
		{
			sum1 = sum1 + a[i];
		}

		System.out.println(sum1);
		
		int sum2 =0;
		for (int i=1; i<=a.length-1 ; i++)
		{
			sum2=sum2+i;
		}
		System.out.println(sum2);
		
		int n = sum2-sum1;
		System.out.println("missing number is:" +n);
	}

}
