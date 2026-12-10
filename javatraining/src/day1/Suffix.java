package day1;

//sum of suffix in subarray right to left

import java.util.*;

public class Suffix {

	public static void main(String[] args) {
		int[] sales = {100, 200, 300, 400, 500};
		int n = sales.length;
		
		long[]suffix = new long[n];    //new array declared
		suffix[n - 1] = sales[n - 1];
		
		for(int i = n - 2; i >= 0; i--) {
			suffix[i] = suffix[i+1] + sales[i];
		}
		
		System.out.println(Arrays.toString(suffix));   //formatting the elements into a readable string
		System.out.println(suffix[2]);
		
	}
			
		
}

