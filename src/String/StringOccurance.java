package String;
import java.util.HashMap;
import java.util.Map;

public class StringOccurance{
    public static void main(String[] args) {

        String str = "automation";

        Map<Character,Integer> map = new HashMap<Character,Integer>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        for (Character key : map.keySet()) {
        	if (map.get(key) < 2) {
            System.out.println(key + " = " + map.get(key));
        }
    }
}
}