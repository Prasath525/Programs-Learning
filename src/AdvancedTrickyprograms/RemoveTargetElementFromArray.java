package AdvancedTrickyprograms;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveTargetElementFromArray {

	    public static void main(String[] args) {
	    	LinkedHashSet<Integer> set = new LinkedHashSet<>();
	        int[] arr = {10, 20, 30, 40, 50};
	        int target = 30;

//	        int count = 0;

	        for (int num : arr) {
	            if (num != target) {
	            	set.add(num); 	
	            }
	        }
	        Integer[] result = set.toArray(new Integer[0]);

	        System.out.println(Arrays.toString(result));
	    }
}
//	                count++;
//	            }
//	        }
//
//	        int[] result = new int[count];
//	        int index = 0;
//
//	        for (int num : arr) {
//	            if (num != target) {
//	                result[index++] = num;
//	            }
//	        }
//
//	        System.out.println(Arrays.toString(result));
//	    }
//	}


