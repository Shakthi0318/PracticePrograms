package InProgramsPrac;

public class whiteSpace {

	public static void main(String[] args) {


		String s = " a  b  c";
		
		String str = s.replaceAll("\\s", "");
		
		System.out.println(str);

	}

}
