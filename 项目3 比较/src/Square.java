
public class Square extends Rectangle {
	protected double side;

	public double getSide() {
		return side;
	}

	public void setSide(double side) {
		this.side = side;
	}
	public Square(double side) {
		super();
		this.side = side;
	}
	public Square() {
		super();
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return this.getSide() * this.getSide();
	}
	
}
