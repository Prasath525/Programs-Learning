package AdvancedTrickyprograms;

public class CountOfVowelsinEachWord {
	    public static void main(String[] args) {

	        String str = "I am learning Java";

	        String[] words = str.split(" ");

	        for (String word : words) {

	            int count = 0;

	            for (int i = 0; i < word.length(); i++) {

	                char ch = Character.toLowerCase(word.charAt(i));

	                if (ch == 'a' || ch == 'e' || ch == 'i'
	                        || ch == 'o' || ch == 'u') {
	                    count++;
	                }
	            }

	            System.out.println(word + " -> " + count);
	        }
	    }
	}
