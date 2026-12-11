package day3;

import java.util.*;
import java.util.Set;

public class HashSetDemo {
	public static void main(String[] args) {
		//Instantiate an object of HashSet
		Set<Integer> hs = new HashSet<>();
		
		//Adding elements
		hs.add(1);
		hs.add(2);
		hs.add(1);
		
		System.out.println("HashSet Size: " + hs.size());
		System.out.println("Elements in HashSet: " + hs);   //only dissimilar values allowed
		
		
	}
}
