package org.numbers;

public class OddAndEvenSeparator {
	public static void main(String[] args) {
		int a=98756256;
		String even="";
		String odd="";
		while (a>0) {
			int num=a%10;
			if (num%2==0 && num !=1) {
				even=even+num;
				
			}
			else {
				odd=odd+num;
			}
			a=a/10;
		}
		String resultone=even+odd;
		Integer valueOf = Integer.valueOf(resultone);
		System.out.println(valueOf);
	}

}
//		String b = String.valueOf(a);  //converting int to string
////		String[] split = b.split("");    //converting string to char
//		String even1="24680";
//		String odd="13579";
//		for (int i = 0; i < b.length(); i++) {
//			for (int j = 0; j < even1.length(); j++) {
//				if (b.equals(get(j))) {
//					String evenvalue=""+b.charAt(i);
//					String even=evenvalue+b;
//					}
//				else {
//					odd=odd+b;
//				}
//			}
//			}
//			
//			
//		String even;
//		String ans=even+odd;
//		System.out.println(ans);
//		
//	}}
