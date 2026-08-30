package org.numbers;

public class SumOfDigits {
	    public static void main(String[] args) {
	    	String s = "12345";
	        char[] ch = s.toCharArray();

	        int sum = 0;

	        for (int i = 0; i < ch.length; i++) {
	            sum = sum + (ch[i] - '0');
	        }

	        System.out.println(sum);
	    }
	}
		

	        
