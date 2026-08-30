package AdvancedTrickyprograms;

public class MissingNumber {
	    public static void main(String[] args) {

	        int[] arr = {1, 2, 3, 5, 6};

	        int n = 6; // Numbers should be from 1 to 6

	        int expectedSum = n * (n + 1) / 2;  // 6*(6+1)/2 =21
	        int actualSum = 0;

	        for (int num : arr) {
	            actualSum += num;
	        }

	        int missingNumber = expectedSum - actualSum;

	        System.out.println("Missing Number: " + missingNumber);
	    }
	}
