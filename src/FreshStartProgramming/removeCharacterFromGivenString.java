package FreshStartProgramming;

public class removeCharacterFromGivenString {

	public static void main(String[] args) {

		String str = "$131#@%   $abcde123 ADCDEF()";
		
	String str2 =	str.replaceAll("[^a-zA-Z0-9]","");
	
	System.out.println(str2);

	}

}
