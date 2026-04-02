package com.hyy.test;

public class Tools {
	public static double fee(Student stus[]) {
		int n = 0; // 次数
		double price = 50.0; // 价格
		for(int i=0; i<stus.length; i++) {
			if(stus[i].getGrade() < 60) {
				n++;
			}
		}
		return n * price;
	}
}
