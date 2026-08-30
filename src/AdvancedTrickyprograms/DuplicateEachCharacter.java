package AdvancedTrickyprograms;

public class DuplicateEachCharacter {
	    public static void main(String[] args) {

	        String str = "abcde";

	        for (int i = 0; i < str.length(); i++) {

	            for (int j = 1; j <= 2; j++) {
	                System.out.print(str.charAt(i));
	            }
	        }
	    }
	}
