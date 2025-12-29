package com.sutharsan;

public class CookieProblem {
//	[1,2,3] - childer
//	[1,4] - cookie
//	GREED FACTOR OG CHILDREEN
	public static void main(String[] args) {
//		int g[] = {1,2,3,4,5};
//		int c[] = {1,4,5,6};
		int g[] = {2};
		int c[] = {1,4,5,6};
		System.out.println(Cookie(g, c));
	}
	public static int Cookie(int g[], int s[]) {
		int i = 0;
		int j = 0;
		while(i < g.length && j < s.length) {
			if(g[i] <= s[j]) {
				i++;
			}
			j++;
		}
		return i;
	}
}
