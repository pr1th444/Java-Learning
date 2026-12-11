package day3;

import java.util.*;

public class HashSetDemo1 {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>(Arrays.asList(101, 204, 320, 450, 875));
		System.out.println(set.contains(875));
	}
}
