
public class TestInterfaces {

	public static void main(String[] args) {
		Employee zs = new Employee("张三", "马尾区", 10010, 15, 12.2);
		Manager ls = new Manager("李四", "福清市", 10001, 22, 21, 5);
		System.out.println(zs.toString());
		System.out.println(ls.toString());
	}

}
