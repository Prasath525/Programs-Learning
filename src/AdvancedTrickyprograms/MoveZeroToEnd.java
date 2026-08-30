package AdvancedTrickyprograms;

import java.util.Arrays;

public class MoveZeroToEnd {
	    public static void main(String[] args) {

	        int[] arr = {1, 3, 5, 5, 0, 0, 4};

	        int index = 0;

	        // Move non-zero elements to the front
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] != 0) {
	                arr[index] = arr[i];
	                index++;
	            }
	        }

	        // Fill remaining positions with zeros
	        while (index < arr.length) {
	            arr[index] = 0;
	            index++;
	        }

	        System.out.println(Arrays.toString(arr));
	    }
	}

