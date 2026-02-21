package AllTheProgram;

public class RemoveJunkOrSpecialChar {

	public static void main(String[] args) {
		
		String s = "@@###$$$$$$$$$$ shakthiandDeepamaya";
		
		s= s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);

	}

}
