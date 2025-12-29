package com.sutharsan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeOverlapping {
	public static void main(String[] args) {
//		intervals = [[1,3],[2,6],[8,10],[15,18]]
		int arr[][] = { {1,3} , {8,10}, {2,6}, {15,18} };
		Merge(arr);
	}
	
	public static void Merge(int intervals[][]) {
		Arrays.sort(intervals, (a, b)-> Integer.compare(a[0], b[0]));
		List<int[]> al = new ArrayList<>();
		
		int current[] = intervals[0];
		
		for(int i=1;i<intervals.length; i++) {
			if(current[1] > intervals[i][0]) {
				current[1] = Math.max(current[1], intervals[i][1]);
			}
			else {
				al.add(current);
				current = intervals[i];
			}
		}
		al.add(current);
		for(int[] i: al) {
			for(int j : i) {
				System.out.print(j+"  ");
			}
			System.out.println();
		}
//		System.out.println(al);
	}
}
