package com;

public class Cylinder extends Circle {
	protected double height;

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public Cylinder(double r, double height) {
		super(r);
		this.height = height;
	}

	public Cylinder() {
		super();
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return Double.parseDouble(String.format("%.2f",2 *super.getArea() + super.getPer() * this.getHeight()));
	}

	
	
}
