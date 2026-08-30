package Array;

public class RemoveDuplicates {

	public static void main(String a[]) {
		int[] ar= {5,2,5,2,7,8,6};
		for (int i = 0; i < ar.length; i++) {
			for (int j = i+1; j < ar.length; j++) {
				if (ar[i] == ar[j]) {
					System.out.println(ar[j]);
				}

			}
		}
	}

}
