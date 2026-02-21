package FreshStartProgramming;

public class revStr {

	public static void main(String[] args) {
	
		String str = "Shakthi";
		
		String rev  = "";
		
	/*	for(int i=0;i<str.length();i++)
		{
			
		}*/
		
		StringBuffer str1 = new StringBuffer(str);
	
		System.out.println(str1.reverse());
	}

}
