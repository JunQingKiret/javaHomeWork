
public class Manager extends Employee implements Add {
	protected int level;
	
	public Manager(String name, String address, int iD, int service_year, double wage, int level) {
		super(name, address, iD, service_year, wage);
		this.level = level;
	}
	public Manager() {
		super();
	}

	@Override
	public double add() {
		return super.wage;
	}
	@Override
	public String toString() {
		return "Manager [level=" + level + ", ID=" + ID + ", service_year=" + service_year + ", wage=" + wage + ", name="
				+ name + ", address=" + address + ", add()=" + add() + "]";
	}

}
