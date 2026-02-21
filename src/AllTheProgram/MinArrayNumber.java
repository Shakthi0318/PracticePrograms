package AllTheProgram;

public class MinArrayNumber {

	public static void main(String[] args) {
		
int a[] = {50,300,40,20,60, 4};
		
		int min = a[0];
		
		for(int i=1; i<a.length;i++)
		{
			if(a[i] < min)
			{
				min=a[i];
			}
				
		}
System.out.println("Minimun number is:" +min);
	}

}
