
public class Employee extends Person implements Add{
	protected int ID, service_year;
	protected double wage;
	public Employee(String name, String address, int iD, int service_year, double wage) {
		super(name, address);
		ID = iD;
		this.service_year = service_year;
		this.wage = wage;
	}
	public Employee() {
		super();
	}
	@Override
	public double add() {
		// TODO Auto-generated method stub
		return this.wage * 1.1;
	}
	@Override
	public String toString() {
		return "Employee [ID=" + ID + ", service_year=" + service_year + ", wage=" + wage + ", name=" + name
				+ ", address=" + address + ", add()=" + add() + "]";
	}
	
	
}
