package day3;

import java.util.*;

public class SumPrevElements {
	public static void main(String[] args) {
		
		Set<Integer> set = new HashSet<>(Arrays.asList(2,4,6,8,10));
		Set<Integer> hs = new HashSet<>();
		for(int num : set) {
			set.add(num);
		}
		int sum = 0;
		for(int ele : set) {
			sum = sum + ele;
			System.out.print(sum + " ");
		}
		
	}
}


