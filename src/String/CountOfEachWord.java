package String;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountOfEachWord {
	public static void main(String args[]) {
		{
			String s[] = "java using automation java".split(" ");
			Map<String, Integer> emp = new LinkedHashMap<String, Integer>();
			for (String c : s) {
				if (emp.containsKey(c)) {
					emp.put(c, emp.get(c) + 1);
				} else {
					emp.put(c, 1);
				}
			}
			System.out.println(emp);
		}
	}
}