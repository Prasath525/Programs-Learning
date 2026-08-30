package AdvancedTrickyprograms;

public class Reverseonlyletters {
	    public static void main(String[] args) {

	        String s = "hav&@#oah&97";

	        StringBuilder letters = new StringBuilder();

	        for (char c : s.toCharArray()) {
	            if (Character.isLetter(c)) {
	                letters.append(c);
	            }
	        }

	        letters.reverse();

	        int j = 0;
	        StringBuilder result = new StringBuilder();

	        for (char c : s.toCharArray()) {
	            if (Character.isLetter(c)) {
	                result.append(letters.charAt(j++));
	            } else {
	                result.append(c);
	            }
	        }

	        System.out.println(result);
	    }
}
