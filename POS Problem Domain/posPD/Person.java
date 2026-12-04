package posPD;

public class Person {

	private Cashier cashier;
	private String name;
	private String address;
	private String city;
	private String state;
	private String zip;
	private String phone;
	private String sSN;

	public Person() {
		// TODO - implement Person.Person
		throw new UnsupportedOperationException();
	}
	/**
	 * 
	 * @param name
	 * @param address
	 * @param city
	 * @param state
	 * @param zip
	 * @param phone
	 * @param sSN
	 * @param cashier
	 */
	public Person(String name, String address, String city, String state, String zip, String phone, String sSN) {
		setName(name);
		setAddress(address);
		setCity(city);
		setState(state);
		setZip(zip);
		setPhone(phone);
		setSSN(sSN);
	}
	
//	NAME
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
//	ADDRESS
	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
//	CITY
	public String getCity() {
		return this.city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
//	STATE
	public String getState() {
		return this.state;
	}
	public void setState(String state) {
		this.state = state;
	}
	
//	ZIP
	public String getZip() {
		return this.zip;
	}
	public void setZip(String zip) {
		this.zip = zip;
	}
	
//	PHONE
	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
//	SSN
	public String getSSN() {
		return this.sSN;
	}
	public void setSSN(String ssn) {
		this.sSN = ssn;
	}
	
//	CASHIER
	public Cashier getCashier() {
		return this.cashier;
	}
	public void setCashier(Cashier cashier) {
		this.cashier = cashier;
	}

	public String toString() {
		// TODO - implement Person.toString
		return
			getName()	+ " " + 
			getAddress()	+ ", " + 
			getCity()	+ "," + 
			getState()	+ " " + 
			getZip()		+ " " + 
			getPhone();
	}

}