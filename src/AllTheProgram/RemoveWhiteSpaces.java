package AllTheProgram;

public class RemoveWhiteSpaces {

	public static void main(String[] args) {
		
		String s = "Shakthi learning      java with     selenium";
		
		s= s.replaceAll("\\s", "");
System.out.println(s);
	}

}
