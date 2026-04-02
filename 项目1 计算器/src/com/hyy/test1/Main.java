package com.hyy.test1;

public class Main {

	public static void main(String[] args) {
		UseCompute com = new UseCompute();
		System.out.println("20+15="+com.useCompute(new Add(), 20, 15));
		System.out.println("20-15="+com.useCompute(new Sub(), 20, 15));
		System.out.println("20*15="+com.useCompute(new Mul(), 20, 15));
		System.out.println("20/15="+com.useCompute(new Div(), 20, 15));
		System.out.println("20%15="+com.useCompute(new Mod(), 20, 15));
	}

}
