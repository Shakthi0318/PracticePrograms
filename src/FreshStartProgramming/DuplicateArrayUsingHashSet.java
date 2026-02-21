package FreshStartProgramming;

import java.util.HashSet;

public class DuplicateArrayUsingHashSet {

	public static void main(String[] args) {
		
		int [] a = {3,4,5,3,6,4};
		
		
		HashSet<Integer> h = new HashSet<Integer>();
		
		for(int i=0; i<a.length;i++)
		{
			if(h.add(a[i])==false)
			{
				System.out.println(a[i]+ "is duplicate array");
			}
		}

	}

}
