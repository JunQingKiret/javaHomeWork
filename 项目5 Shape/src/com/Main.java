package com;

public class Main {

	public static void main(String[] args) {
		Circle c = new Circle(8.8);
		System.out.println("圆A的半径是"+c.getR()+"，面积是"
		+c.getArea()
		+"，周长是"+c.getPer()+"。");
		Cylinder cy = new Cylinder(3.2, 8);
		System.out.println("圆柱B的高度是"+cy.getHeight()+"，面积是"
				+cy.getArea()+"。");
	}

}
