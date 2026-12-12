package day4;

import java.util.Arrays;
import java.util.Collections;

public class SortMethod {
	public static void main(String[] args) {
		Integer[] arr = {50,10,40,30,20};
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		Arrays.sort(arr,Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));
	}
}
