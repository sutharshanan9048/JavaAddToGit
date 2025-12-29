package com.sutharsan;

public class JumpGame {
	public static void main(String[] args) {
		int arr[] = {2,0,1,0,4};
		System.out.println(Check(arr));
	}
	public static boolean Check(int arr[]) {
		int current = 0;
		for(int i=0;i<arr.length;i++) {
//			 if(current < i) return false;
//			current = Math.max(current, arr[i] + i);
			if(current < i) return false;
			else if(current == i) {
				current = arr[i] + i;
			}
			else {
				current = Math.max(current, arr[i] + i);
			}
		}
		return true;
	}
}
