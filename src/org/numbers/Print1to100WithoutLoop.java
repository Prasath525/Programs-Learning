package org.numbers;

public class Print1to100WithoutLoop {

	    static void print(int n) {

	        if (n > 100) {
	            return;
	        }

	        System.out.println(n);

	        print(n + 1);
	    }

	    public static void main(String[] args) {

	        print(1);
	    }
	}
