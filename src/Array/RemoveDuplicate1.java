package Array;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicate1 {
	public static void main(String[] args) {
		int[] a = { 700, 200, 200, 400, 500 };
		Set<Integer> s = new HashSet<Integer>();
		for (int i = 0; i < a.length; i++) {
			s.add(a[i]);
		}
		
			System.out.println(s);

		}
	}
