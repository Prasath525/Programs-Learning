package String;

public class CountSmallCapsAndSpecialCharater {
	public static void main(String[] args) {
		String s = "Hi Welcome To Java Classes Tommorow At 2.00p.m!!";
		int small = 0;
		int capital = 0;
		int numbers = 0;
		int special = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
				small++;
			} else if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
				capital++;
			} else if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
				numbers++;
			} else {
				special++;
			}
		}
		System.out.println("total no of small letters:" + small);
		System.out.println("total no of capital letters:" + capital);
		System.out.println("total no of digits :" + numbers);
		System.out.println("total no of special characters:" + special);
	}
}