package String;

public class Decoding {
    public static void main(String[] args) {

        String s = "a2b1d6";
        String result = "";

        for(int i = 0; i < s.length(); i += 2) {

            char ch = s.charAt(i);
            int count = Character.getNumericValue(s.charAt(i + 1));

            for(int j = 1; j <= count; j++) {
                result += ch;
            }
        }

        System.out.println(result);
    }
}