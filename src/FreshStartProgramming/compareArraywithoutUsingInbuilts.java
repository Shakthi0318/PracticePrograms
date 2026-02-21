package FreshStartProgramming;

public class compareArraywithoutUsingInbuilts {

	public static void main(String[] args) {
		
		int [] a = {1,2,3,4,5};
		int [] b = {1,2,3,4,5,6,7};
		
		boolean comparstatus = true;
		
		if(a.length == b.length) {
			
			for(int i=0; i<a.length;i++)
			{
				if(a[i]!=b[i]) {
					comparstatus = false;
					break;
				}
			}
			
			
		}else {
			comparstatus=false;
		}

		if(comparstatus)
		{
			System.out.println("both are equal");
		}else
		{
			System.out.println("not equal");
		}
	}

}
