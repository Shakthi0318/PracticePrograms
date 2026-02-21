package FreshStartProgramming;

public class removeTheOccurence {

	public static void main(String[] args) {
		
		String str = "RishavShakthi";
		
		int before= str.length();
		
		String str2 = str.replace("a","");
		
		int after = str2.length();
		
		System.out.println(before+" "+after);

	}

}
