package com.sutharsan;

import java.util.Arrays;

public class OverlapMeeting {
	public static void main(String[] args) {
//		intervals = [[7,10],[2,4]]
//		[[0,30],[5,10],[15,20]]
		int arr[][] = { {7,10}, {6,9}, {2,4} };
		System.out.println(Meeting(arr));
	}
	public static boolean Meeting(int interval[][]) {
		Arrays.sort(interval, (a, b)->Integer.compare(a[0], b[0]));
		for(int i = 1; i < interval.length; i++) {
			if(interval[i-1][1] > interval[i][0]) {
				return false;
			}
		}
		
		return true;
	}
}
