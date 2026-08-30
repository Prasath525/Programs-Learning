package org.numbers;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		int n, a, b = 0, rev = 0;
		int count = 0;
		Scanner an = new Scanner(System.in);
		System.out.println("Enter a number");
		n = an.nextInt();
		a = n;
		while (a > 0) {
			b = a % 10;
			rev = (rev * 10) + b;
			a = a / 10;
		}
		if (n == rev) {
			System.out.println("palindrome");
		} else {
			System.out.println("Not palindrome Number");
		}
	}
}
