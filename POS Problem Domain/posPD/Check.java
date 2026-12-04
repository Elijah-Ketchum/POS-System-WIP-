package posPD;

public class Check extends AuthorizedPayment {

	private String routingNumber;
	private String accountNumber;
	private String checkNumber;

	public Check() {
		
	}

	/**
	 * 
	 * @param amount
	 * @param accountNumber
	 * @param routingNumber
	 */
	public Check(Sale mySale, String amount, String accountNumber, String routingNumber, String checkNumber) {
		setAccountNumber(accountNumber);
		setRoutingNumber(routingNumber);
		setCheckNumber(checkNumber);
		mySale.addPayment(this);
	}
	
//	ROUTING NUMBER
	public String getRoutingNumber() {
		return routingNumber;
	}
	public void setRoutingNumber(String routingNumber) {
		this.routingNumber = routingNumber;
	}

//	ACCOUNT NUMBER
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

//	CHECK NUMBER
	public String getCheckNumber() {
		return checkNumber;
	}
	public void setCheckNumber(String checkNumber) {
		this.checkNumber = checkNumber;
	}

	public Boolean isAuthorized() {
		// TODO - implement Check.isAuthorized
		throw new UnsupportedOperationException();
	}

	public String toString() {
		// TODO - implement Check.toString
		throw new UnsupportedOperationException();
	}

}