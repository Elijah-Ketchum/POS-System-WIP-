package posPD;

public class Register {

	private CashDrawer cashDrawer;
	private String number;
	private Session session;

//	CONSTRUCTORS
	public Register() {
		setCashDrawer(new CashDrawer());
	}
	/**
	 * 
	 * @param number
	 */
	public Register(Store myStore, String number) {
		this();
		setNumber(number);
		myStore.addRegister(this);
	}
	
//	NUMBER
	public String getNumber() {
		return this.number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	
//	CASH DRAWER
	public CashDrawer getCashDrawer() {
		return this.cashDrawer;
	}
	public void setCashDrawer(CashDrawer cashDrawer) {
		this.cashDrawer = cashDrawer;
	}

//	TO STRING
	public String toString() {
		return getNumber();
	}

}