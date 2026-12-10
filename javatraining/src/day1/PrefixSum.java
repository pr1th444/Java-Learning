package day1;

//sum of prefix in subarray left to right

import java.util.*;

public class PrefixSum {

	public static void main(String[] args) {
		int[] sales = {100, 200, 300, 400, 500};
		int n = sales.length;
		
		long[]prefix = new long[n];    //new array declared
		prefix[0] = sales[0];
		
		for(int i = 1; i < n; i++) {
			prefix[i] = prefix[i-1] + sales[i];
		}
		
		System.out.println(Arrays.toString(prefix));   //formatting the elements into a readable string
		System.out.println(prefix[2]);
		
	}
			
		
}

