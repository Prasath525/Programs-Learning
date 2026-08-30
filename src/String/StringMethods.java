package String;

public class StringMethods {
	public static void main(String[] args) {
		String s="Sanjeev Adharva";
		String S1="Sanjeev adharvaA";
		String concat = s.concat(S1);
		System.out.println(concat);
		char charAt = s.charAt(1);
		System.out.println(charAt);
		boolean equals = s.equals(S1);
		System.out.println(equals);
		boolean equalsIgnoreCase = s.equalsIgnoreCase(S1);
		System.out.println(equalsIgnoreCase);
		boolean contains = S1.contains(s);
		System.out.println(contains);
		String upperCase = s.toUpperCase();
		System.out.println(upperCase);
		String substring = s.substring(3);
		System.out.println(substring);
		int indexOf = s.indexOf(4);
		System.out.println(indexOf);
		String replaceAll = S1.replaceAll("Sanjeev", "SANjEEV");
		System.out.println(replaceAll);
		int compareToIgnoreCase = s.compareToIgnoreCase(S1);
		System.out.println(compareToIgnoreCase);
		String[] split = s.split(" ");
		System.out.println(split);
		int length = split.length;
		System.out.println(length);
		for (String s3 : split) {
			System.out.println(s3);
		}
		
	}

}
