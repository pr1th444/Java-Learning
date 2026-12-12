package day4;

import java.util.Arrays;

public class TwiceRotation {
	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50};
		for(int j = 1; j <= 2; j++) {			//using another loop to rotate elements twice
			
			int last = arr[arr.length - 1];
			for(int i = arr.length - 1; i > 0; i--) {
				arr[i] = arr[i - 1];
				
			}
			arr[0] = last;
			
			
		}
		System.out.println(Arrays.toString(arr));
	}
}
