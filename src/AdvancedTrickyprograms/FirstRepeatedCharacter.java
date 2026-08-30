package AdvancedTrickyprograms;

public class FirstRepeatedCharacter {
	public static void main(String[] args) {

        String str = "aabbfcdeff";

        System.out.print("Repeated Characters : ");
        for (int i = 0; i < str.length(); i++) {
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j))
                    count++;
            }

            if (count > 1) {
                System.out.print(str.charAt(i) + " ");
                break;
            }
        }
	}
}



