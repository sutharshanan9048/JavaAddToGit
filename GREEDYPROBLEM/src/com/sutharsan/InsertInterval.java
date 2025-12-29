package com.sutharsan;

import java.util.ArrayList;
import java.util.List;

public class InsertInterval {
	public static void main(String[] args) {
		int arr[][] = { {1,2}, {3,5}, {8,9} };
		int newarr[] = {4, 7};
		int Interval[][] = InsertIntervals(arr, newarr);
	}
	
	public static int[][] InsertIntervals(int intervals[][], int newInterval[]) {
		List<int[]> result = new ArrayList<int[]>();
		int i = 0;
		int n = intervals.length;
		
		while(i < n && intervals[i][1] < newInterval[0]) {
			result.add(intervals[i]);
			i++;
		}
		
		while(i < n && intervals[i][0] < newInterval[1]) {
			newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
			newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
			i++;
		}
		result.add(newInterval);
		
		while( i < n) {
			result.add(intervals[i]);
			i++;
		}
//		for(int[] k : result) {
//			for(int j : k) {
//				System.out.print(j +" ");
//			}
//			System.out.println();
//		}
		return result.toArray(new int[result.size()][]);
	}
}
