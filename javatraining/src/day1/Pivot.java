package day1;
import java.util.*;

public class Pivot {

	public static void main(String[] args) {
		int[] arr = {1, 7, 3, 6, 5, 6};
		long total = 0;
		long leftSum = 0;
		for(int value : arr) {					//for-each loop
			total = total + value;
		}
		
		int pivot = -1;
		for(int i = 0; i < arr.length; i++) {
			long rightSum = total - leftSum - arr[i];
			if (leftSum == rightSum) {
				pivot = i;
				break;
			}
			leftSum = leftSum + arr[i];
		}
		
		System.out.println("Pivot Index: " + pivot);
		
		
		
	}
			
		
}
