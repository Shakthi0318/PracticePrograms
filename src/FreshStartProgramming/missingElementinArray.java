package FreshStartProgramming;

public class missingElementinArray {

	public static void main(String[] args) {
		
		int []  a = {1,2,3,4,6};
		
		int sum =0;
		
		//sum without missing element
		
		for(int i=1;i<=6;i++)
		{
			sum = sum + i;
		}
			System.out.println(sum);
			
			//sum with miss
			int sumwithmisselement =0;
			
			for(int e:a)
			{
				sumwithmisselement = sumwithmisselement + e;
			}
			System.out.println(sumwithmisselement);
			System.out.println(sum - sumwithmisselement);
	}

}
