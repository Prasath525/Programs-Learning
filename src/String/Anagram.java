package String;

import java.util.HashMap;
import java.util.Map;

public class Anagram {
	public static void main(String[] args) {
		String[] str1 = "listen".split("");
	
		String[] str2 = "silent".split("");
		
		// if(str1.length() != str2.length()){
		// System.out.println("Second string is not a rotation of first string");
		// }
		// else {
		// //Concatenate str1 with str1 and store it in str1
		// str1 = str1.concat(str1);
		// //Check whether str2 is present in str1
		// if(str1.indexOf(str2) != -1)
		// System.out.println("Second string is a rotation of first string");
		// else
		// System.out.println("Second string is not a rotation of first string");
		// }
		// }
		// }

		Map<String, Integer> m = new HashMap<String,Integer>();
		for (String string1 : str1) {
			if (m.containsKey(string1)) {
				Integer integer = m.get(string1);
				m.put(string1, integer+1);
				
			}
			else {
				m.put(string1, 1);
			}
//			System.out.print(m);
			
			}
		Map<String, Integer> m2 = new HashMap<String,Integer>();
		for (String string2 : str2) {
			if (m2.containsKey(string2)) {
				Integer intege = m2.get(string2);
				m2.put(string2, intege+1);
				
			}
			else {
				m2.put(string2, 1);
			}
//			System.out.println(m2);
			
			}
		if (m.equals(m2)) {
			System.out.println("anagram");
		}
		else {
			System.out.println("not anagram");
		}
			
		}
			
		}
	

