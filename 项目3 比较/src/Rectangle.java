
public class Rectangle {
	protected double length, wideth;
	public double getLength() {
		return length;
	}

	public void setLength(double length) {
		this.length = length;
	}

	public double getWideth() {
		return wideth;
	}

	public void setWideth(double wideth) {
		this.wideth = wideth;
	}

	public Rectangle(double length, double wideth) {
		super();
		this.length = length;
		this.wideth = wideth;
	}
	public Rectangle() {
		super();
	}
	public double getArea() {
		return this.getLength() * this.getWideth();
	}
}
