package String;

public class PrintOnlyNumbers {
		public static void main(String[] args) {
			String s = "Hi Welcome To Java Classes Tommorow At 2.00p.m!!";
			String small = "";
			String capital ="";
			String numbers = "";
			String special ="";
			for (int i = 0; i < s.length(); i++) {
				if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
					small=small+s.charAt(i);
				} else if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
					capital+=s.charAt(i);
				} else if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
					numbers+=s.charAt(i);
				} else {
					special+=s.charAt(i);
				}
			}
			System.out.println("total no of small letters:" + small);
			System.out.println("total no of capital letters:" + capital);
			System.out.println("total no of digits :" + numbers);
			System.out.println("total no of special characters:" + special);
		}
	}