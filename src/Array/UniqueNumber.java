package Array;

import java.util.TreeSet;

public class UniqueNumber {
	public static void main(String args[]) {
//		int[] ar = new int[5];
//		ar[0] = 5;
//		ar[1] = 2;
//		ar[2] = 2;
//		ar[3] = 7;
//		ar[4] = 6;
		int[] ar= {5,2,2,7,6};
		TreeSet<Integer> treeSet = new TreeSet<>();
		for (int i = 0; i < ar.length; i++) {
			treeSet.add(ar[i]);

		}
		System.out.println(treeSet);
	}
}
