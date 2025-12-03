package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		
		
	}
		
		
		
	public static int[] change(int [] a, int[] b, int start, int end) {

		if (end <= start) {
			return new int[0];
		}

		if (Arrays.compare(a, b) != 0) {
			return Arrays.copyOf(a,  a.length);
		}

		int[] sorted = Arrays.copyOf(a, a.length);
		Arrays.sort(sorted);

		return Arrays.copyOfRange(sorted, start, end);

	}
		
}