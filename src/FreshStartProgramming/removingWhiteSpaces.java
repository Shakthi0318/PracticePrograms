package FreshStartProgramming;

public class removingWhiteSpaces {

	public static void main(String[] args) {
		
		String str = "A  B  C";
		
		String str2 = str.replaceAll("\\s","");
		
		System.out.println(str2);
		
		
	}

}
