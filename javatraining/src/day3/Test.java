package day3;

public class Test {
	public static void main(String[] args) {
		String s1 = new String("Hello");
		String s2 = new String("Hello");
		
		if(s1 == s2) {						//compares reference value
			System.out.println("equals");
		}
		else {
			System.out.println("not equals");
		}
		
		if(s1.equals(s2)) {					//compares content
			System.out.println("equals");
		}
		else {
			System.out.println("not equals");
		}
	}
}
