package AllTheProgram;

public class ArraysEqualUsingLogic {

	public static void main(String[] args) {
		
		int a1[] = {1,2,3,4,5,6};
		int a2[] = {1,2,3,4,5};

		boolean s= true;
		
		if(a1.length == a2.length)
		{
			
			for(int i=0; i<a1.length;i++)
			{
				if(a1[i]!=a2[i])
				{
					s=false;
				}
			}
			
		}
		else
		{
			s=false;
		}
		if(s==true)
		{
			System.out.println("arrays are equal");
		}else
		{
			System.out.println("arrays are not equal");
		}
	}

}
