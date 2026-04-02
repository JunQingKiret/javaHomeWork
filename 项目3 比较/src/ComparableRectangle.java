
public class ComparableRectangle extends Rectangle implements CompareObject {
	public ComparableRectangle(double length, double wideth) {
		super(length, wideth);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int compareTo(Object o) {
		ComparableRectangle a = (ComparableRectangle)o;
		int r = 0;
		if(this.getArea() > a.getArea()) {
			r = 1;
		}
		if(this.getArea() < a.getArea()) {
			r = -1;
		}
		return r;
	}

}
