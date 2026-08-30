package AdvancedTrickyprograms;

public class ReverseThirdWordAlone{
    public static void main(String[] args) {

        String s = "I am using java";

        String[] words = s.split(" ");

        String word = words[2];

        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse += word.charAt(i);
        }

        words[2] = reverse;

        for (String w : words) {
            System.out.print(w + " ");
        }
    }
}


