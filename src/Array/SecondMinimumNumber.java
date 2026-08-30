package Array;

public class SecondMinimumNumber {
	public static void main(String[] args) {
		int a[] = { -12, 45, -23, 64, -100, 24 };
		int n=a.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				int temp = 0;
				if (a[i] < a[j]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for (int k = 0; k < n; k++) {
			System.out.println(a[k]+",");
		}
		System.out.println("The Second minimum number is " + a[a.length - 2]);
	}
}
