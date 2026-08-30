package Array;

import java.util.Arrays;
import java.util.List;

public class ArrayMethods {
	public static void main(String[] args) {
		int[] a = { 1, 6, 5 ,2};
		int[] b = { 4, 5, 6 ,1};
		int length = a.length;
		System.out.println(length); //To find length of array
		List<int[]> asList = Arrays.asList(a);
		System.out.println(asList);
		int binarySearch = Arrays.binarySearch(a, 5 ); // To find index of a specified value
		System.out.println("print index of 1 in a " + binarySearch);
		                                      //array,from,to,keyvalue
		int binarySearch2 = Arrays.binarySearch(a, 1, 4, 6); // To find specified value in between index vale
		System.out.println(binarySearch2);
		boolean equals = Arrays.equals(a, b); //Compare the values in exact state
		System.out.println(equals);
		String string = a.toString();
		System.out.println(string);
		int length2 = string.length();
		System.out.println(length2);
		String string2 = Arrays.toString(a);
		System.out.println(string2);
		char charAt = string2.charAt(4);
		System.out.println(charAt);
	
	}

}
