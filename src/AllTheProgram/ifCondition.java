package AllTheProgram;

public class ifCondition {

	public static void main(String[] args) {
		
		String s = "Bangalore, India";
		
		if(s.endsWith("India"))
		{
			if(s.contains("Bangalore")) {
			System.out.println("Your city is Bangalore");
			}
			else if(s.contains("India"))
			{
				System.out.println("India");
			}else
				{
		          System.out.println(s.split(",")[0]);
				}
		}else {
			System.out.println("Nothing ");
		}
	}

}
