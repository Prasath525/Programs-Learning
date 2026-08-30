package String;

public class Vowels {
	public static void main(String[] args) {
		String a = "welcome";
		int vowels = 0;
		int nonVowels = 0;
		for (int i = 0; i < a.length(); i++) {
			char ch = a.charAt(i);
			if (ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O'
					|| ch == 'u' || ch == 'U') {
				vowels++;
			} else {
				nonVowels++;
			}
		}
		System.out.println("No. of vowels =" + vowels);
		System.out.println("No. of Non-vowels =" + nonVowels);
	}
}
