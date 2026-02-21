package AllTheProgram;

public class LinearSearchOrSequentialSearch {

	public static void main(String[] args) {
		
		
		int a[] = {10,20,40,50,30};
		
		int search_element = 20;
		
		boolean f = false;
		
		for(int i=0; i<a.length;i++)
		{
			if(search_element ==a[i])
			{
				System.out.println("Element found at:" +i);
				f = true;
				break;
			}
		}
		if(f==false) {

	
			System.out.println("Element not found");
		}
	}

}
