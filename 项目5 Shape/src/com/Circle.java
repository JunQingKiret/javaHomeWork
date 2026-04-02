package com;

public class Circle extends Shape {
	protected double r;
	
	public double getR() {
		return r;
	}

	public void setR(double r) {
		this.r = r;
	}
	
	public Circle(double r) {
		super();
		this.r = r;
	}

	public Circle() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return Double.parseDouble(String.format("%.2f", Math.PI * this.getR() * this.getR())); // PI * R2
	}
	public double getPer() {
		return Double.parseDouble(String.format("%.2f",Math.PI * 2 * r)); // 2*Pi*R
	}
}
