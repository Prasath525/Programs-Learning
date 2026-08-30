package String;

public class ReverseString {
	public static void main(String args[]) {
		
		String s = "java using automation";
		String[] split = s.split(" ");
		String rev="";
		for (int i = split.length-1; i>= 0; i--) {
			rev = rev + split[i]+" ";
		}
		System.out.println(rev);
	}
}


