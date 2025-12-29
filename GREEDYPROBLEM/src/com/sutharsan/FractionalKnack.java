package com.sutharsan;

import java.util.Arrays;

public class FractionalKnack {
	public static void main(String[] args) {
		int val[] = {60, 100,120};
		int wt[] = {10, 20, 30};
		Knapsack(val, wt, 50);
	}
	
	public static void Knapsack(int val[], int wt[], int capacity) {
		double answer = 0.0;
		int ratio[][] = new int[wt.length][2];
		for(int i = 0 ; i < val.length; i++) {
			ratio[i][0] = val[i];
			ratio[i][1] = wt[i];
		}
		Arrays.sort(ratio, (a, b)->Double.compare((double)b[0] / b[1] , (double) a[0] / a[1]));
		
		for(int i = 0;i < ratio.length; i++) {
			if(ratio[i][1] <= capacity) {
				answer += ratio[i][0];
				capacity -= ratio[i][1];
			}
			else {
				answer += capacity * (ratio[i][0] / ratio[i][1]);
			}
		}
		System.out.println(answer);
	}
}
