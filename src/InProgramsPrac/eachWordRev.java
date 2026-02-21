package InProgramsPrac;

public class eachWordRev {

	public static void main(String[] args) {
		
		String s  = "My son name is Rishav";
		
				String[] words = s.split(" ");
				
				String reversedString = " ";
				
				for(String word:words)
				{
					String rev = " ";
					
					for(int i=word.length()-1;i>=0; i--)
					{
						rev = rev + word.charAt(i);
				
					}
					reversedString = reversedString + rev;
				}

				System.out.println(reversedString);
	}

}
