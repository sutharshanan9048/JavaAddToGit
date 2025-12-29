package com.sutharsan;

import java.util.Arrays;

public class Overlapping {
	public static void main(String[] args) {
		int arr[][] = { {1,2}, {2,3}, {3,4},{1,3} };
		
		System.out.println(countOverlaping(arr));
		
	}
	public static int countOverlaping(int interval[][]) {
		int count = 0;
		Arrays.sort(interval,(a,b)->Integer.compare(a[1],b[1]));
		int pre = interval[0][1];
		for(int i = 1;i < interval.length; i++) {
			if(pre > interval[i][0]) {
				count++;
			}
			else {
				pre = interval[i][1];
			}
			
		}
		return count;
	}
}
