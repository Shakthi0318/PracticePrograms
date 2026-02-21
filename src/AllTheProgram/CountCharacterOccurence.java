package AllTheProgram;

public class CountCharacterOccurence {

	public static void main(String[] args) {
		
		String s = "Shakthi learning java";
		
		int totalcount = s.length();
		
		int aftercount = s.replace("i", "").length();
		
		int count = totalcount - aftercount;
		
		System.out.println(count);
		
	System.out.println(s.replace("i", ""));
		

	}

}
