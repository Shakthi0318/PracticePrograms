package FreshStartProgramming;

public class strReverseEachword {

	public static void main(String[] args) {


		String str = "My Name is Shakthi";
		
		String[] words = str.split(" ");
		
		String reversedString = " ";

		for(String word: words) {
			
			String rev = " ";
			
			for(int i=word.length()-1;i>=0;i--)
			{
				rev = rev + word.charAt(i);
			}
			
		reversedString = reversedString + rev;
		
	}
		
		System.out.println(reversedString);
	}

}
