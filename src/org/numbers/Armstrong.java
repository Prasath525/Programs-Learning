package org.numbers;

import java.util.Scanner;

public class Armstrong {
	public static void main(String[] args) {
		int n, a, num = 0, arm = 0;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number");
		n = s.nextInt();
		a = n;
		while (a > 0) {
			num = a % 10;
			arm = arm + (num * num * num);
			a = a / 10;
		}
		if (n == arm) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not armstrong Number");
		}
	}
}
