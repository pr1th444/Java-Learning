package day3;

import java.util.*;

public class HashSetDemo2 {
	public static void main(String[] args) {
		int[] nums = {1,2,1,3,2,4};
		Set<Integer> set = new HashSet<>();
		for(int num : nums) {
			set.add(num);
		}
		System.out.println(set);
	}
}
