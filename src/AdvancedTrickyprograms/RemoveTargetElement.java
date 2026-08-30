package AdvancedTrickyprograms;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveTargetElement {
	 public static void main(String[] args) {

	        int[] arr1 = {1, 2, 3, 4};
	        int[] arr2 = {3, 4, 5, 6};

	        int oldValue = 3;
	        int newValue = 30;

	        LinkedHashSet<Integer> set = new LinkedHashSet<>();

	        for (int num : arr1) {
	            if (num == oldValue)
	                set.add(newValue);
	            else
	                set.add(num);
	        }

	        for (int num : arr2) {
	            if (num == oldValue)
	                set.add(newValue);
	            else
	                set.add(num);
	        }

	        Integer[] result = set.toArray(new Integer[0]);

	        System.out.println(Arrays.toString(result));
	    }
}
