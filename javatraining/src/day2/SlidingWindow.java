package day2;

//fixed size sliding window basic

public class SlidingWindow {
	public static void main(String[] args) {
		int[] arr = {100,200,300,400,500,600,700,800};
		int target = 1200;
		
		for(int i = 0; i < arr.length - 3; i++) {
			int sum = arr[i] + arr[i+1] + arr[i+2];
			if(sum == target) {
				System.out.println(arr[i] + " " + arr[i+1] + " " + arr[i+2]);
				
			}
			
		}
		
	}
}
	

