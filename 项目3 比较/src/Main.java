
public class Main {

	public static void main(String[] args) {
		ComparableRectangle r1 = new ComparableRectangle(8, 8);
		ComparableRectangle r2 = new ComparableRectangle(8, 8);
		int result = r1.compareTo(r2);
		String s = result>0? "大于": result<0? "小于": "相等";
		System.out.println("对象r1比对象r2是"+s+"关系");
		ComparableSquare s1 = new ComparableSquare(5);
		ComparableSquare s2 = new ComparableSquare(8);
		result = s1.compareTo(s2);
		switch(result) {
		case 0:
			System.out.println("对象s1和比较对象s2的关系是相等");
			break;
		case 1:
			System.out.println("对象s1和比较对象s2的关系是大于");
			break;
		case -1:
			System.out.println("对象s1和比较对象s2的关系是小于");
			break;
		}
		
		
//		if(result > 0) {
//			System.out.println("对象r1比较对象r2比较大");
//		}
//		else if(result < 0) {
//			System.out.println("对象r1比较对象r2比较小");
//		}
//		else {
//			System.out.println("对象r1比较对象r2相等");
//		}
//		switch(result) {
//			case 0: result == 0
//				System.out.println("对象r1比较对象r2相等");
//				break;
//			case 1: result == 1
//				System.out.println("对象r1比较对象r2比较大");
//				break;
//			case -1: result == -1
//				System.out.println("对象r1比较对象r2比较大");
//				break;
//		}
	}

}
