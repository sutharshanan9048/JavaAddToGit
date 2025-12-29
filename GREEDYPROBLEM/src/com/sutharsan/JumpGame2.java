package com.sutharsan;

public class JumpGame2 {
	public static void main(String[] args) {
//		 many jums to reach the n-1 place (takes only minimum jumps required)
		int arr[] = {2,3,1,1,4};
		int answer = new JumpGame2().Jump(arr);
		System.out.println(answer);
	}
	public int Jump(int arr[]) {
		int count = 0;
		int current = 0;
		int max = 0;
		for(int i = 0; i < arr.length - 1; i++) {
			max = Math.max(max, arr[i] + i);
			
			if(current == i) {
				current = max;
				count++;
			}
		}
		
		return count;
	}
}
