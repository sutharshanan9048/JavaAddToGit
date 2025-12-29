package com.sutharsan;

public class UnboundedKnapSack {
	public static void main(String[] args) {
		float val[] = {14, 27, 44, 19};
		float wt[] = {6, 7, 9, 8};
		Bounded(val, wt, 50);
	}
	public static void Bounded(float val[], float wt[], int capacity) {
		float index = -1;
		float maxValue = Float.MIN_VALUE;
		for(int i = 0;i< val.length;i++) {
			float ratio = val[i] / wt[i];
			
			if(ratio > maxValue) {
				index = i;
				maxValue = ratio;
			}
			
		}
		float ans = capacity * maxValue;
		System.out.println(ans);
	}
}
