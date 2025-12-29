package com.sutharsan;

import java.util.Arrays;

public class BallonBursting {
	public static void main(String[] args) {
		int arr[][] = { {1,4} , {4, 6}, {6,8} };
		
		System.out.println(Burst(arr));
	}
	public static int Burst(int bollon[][]) {
		int count = 1;
		
		Arrays.sort(bollon, (a, b)-> Integer.compare(a[1], b[1]));
		int pre = bollon[0][1];
		for(int i=1;i < bollon.length;i++) {
			if(pre < bollon[i][0]) {
				pre = bollon[i][1];
				count++;
			}
		}
		
		return count;
	}
}
