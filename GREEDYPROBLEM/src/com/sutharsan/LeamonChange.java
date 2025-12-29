package com.sutharsan;

public class LeamonChange {
	public static void main(String[] args) {
		//give the crt change to the customer otherwise return false;
		
		int bill[] = {5,5,5,10,20};
		System.out.println(Leamon(bill));
	}
	public static boolean Leamon(int bill[]) {
		int five = 0;
		int ten = 0;
		int twenty = 0;
		
		for(int i : bill) {
			if(i != 5 && i != 10 && i != 20) {
				System.out.println("worong input..");
				return false;
			}
			if(i == 5) {
				five++;
			}
			else if(i == 10) {
				if( five > 0) {
					five--;
					ten++;
				}else {
					return false;
				}
			}
			else {
				if(five >= 3) {
					five -= 3;
				}
				else if(five > 0 && ten > 0) {
					five--;
					ten--;
				}
				else {
					return false;
				}
			}
		}
		
		return true;
	}
}
