package AllTheProgram;

import java.util.HashSet;

public class DuplicatArrayUsingHashSet {

	public static void main(String[] args) {
		
		String a[] = {"java","C", "C++", "Pyth", "java"};
		
		HashSet <String> langs = new HashSet();
		
		/* System.out.println(langs.add("Java"));
		System.out.println(langs.add("Python"));
		System.out.println(langs.add("Java"));*/
		
		boolean flag = false;
		
		for(String X:a)
		{
			if(langs.add(X)== false)
			{
				System.out.println("duplicate element:" + X);
				flag = true;
				
			}
		}
		if(flag == false) {
			System.out.println("not found duplicate");
		}

	}

}
