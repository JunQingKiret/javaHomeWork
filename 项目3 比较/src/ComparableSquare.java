
public class ComparableSquare extends Square implements CompareObject {
	public ComparableSquare(double side) {
		super(side);
	}

	@Override
	public int compareTo(Object o) {
		ComparableSquare a = (ComparableSquare)o;
		int r = 0;
		if(this.getArea() > a.getArea()) {
			r = 1;
		}else if(this.getArea() < a.getArea()){
			r = -1;
		}
		return r;
	}

}
