package Array;

import java.util.Arrays;

public class AscendingOrder {
	public static void main(String[] args) {
		int temp;
		int[] a= {100,500,200,7800};
		int n = a.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				if (a[i] > a[j]) { 
					temp = a[i]; //100
					a[i] = a[j];  //a[j]=100,200,500,7800
					a[j] = temp;
				}
			}
		}
		System.out.print("Ascending Order:");
//		for (int k = 0; k < n; k++) {
//			System.out.print(a[k] + ",");
		System.out.println(Arrays.toString(a));
		}
	}
