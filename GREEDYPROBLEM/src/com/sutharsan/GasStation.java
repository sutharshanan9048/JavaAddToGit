package com.sutharsan;

public class GasStation {
	public static void main(String[] args) {
		int gas[] = {1,2,3,4,5};
		int cost[] = {3,4,5,1,2};
		
		System.out.println(Checking(gas, cost));
	}
	public static int Checking(int gas[], int cost[]) {
		int sumGas = 0;
		int sumCost = 0;
		for(int i : gas) sumGas+= i;
		for(int i : cost) sumCost += i;
		if(sumCost > sumGas) return -1;
		
		int currentPost = 0;
		int currentSum = 0;
		for(int i=0;i < gas.length; i++) {
			currentSum += gas[i] - cost[i];
			if(currentSum < 0) {
				currentSum = 0;
				currentPost = i + 1;
			}
		}
		return currentPost;
	}
}
