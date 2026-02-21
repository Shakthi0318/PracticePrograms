package AllTheProgram;

public class DuplicateElementInArray {

	public static void main(String[] args) {

		String a[] = {"java","C", "C++", "Pyth", "java"};
		
		boolean flag = false;
		for(int i=0; i<a.length;i++)
		{
			 for(int j=i+1; j<a.length; j++)
			 {
				 if(a[i]==a[j])
				 {
					 System.out.println("Duplicate element:" +a[j]);
					 flag=true;
				 }
			 }
		}
       if(flag == false) {
    	   System.out.println("Duplicate not found");
       }
	}

}
