package day1;

//sum of subarray

import java.util.*;

public class SubarraySum {

	public static void main(String[] args) {
		int[] sales = {100, 200, 300, 400, 500};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter starting index:");
      int start = sc.nextInt();
      System.out.println("Enter ending index:");
      int end = sc.nextInt();
		int sum = 0;
		
		for(; start <= end; start++) {
			sum += sales[start];
		}
		
		System.out.println(sum);
		
	}
			
		
}

