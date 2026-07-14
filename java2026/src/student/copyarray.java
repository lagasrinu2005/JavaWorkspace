package student;

public class copyarray {

	public static void main(String[] args) {
		int[] arr1 = { 1, 2, 4, 6, 7 };
		int[] arr = new int[arr1.length];
		for (int i = 0; i < arr.length; i++) {
			arr1[i] = arr[i];
		}
		System.out.println("copy the arrayis");
		for (int i = 0; i < arr.length; i++) {
			System.out.print("" + arr1[i]);
		}

	}
}
