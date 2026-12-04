package posPD;

import java.math.BigDecimal;

public class CashDrawer {

	private BigDecimal cashAmount;
	private int position;

//	CONSTRUCTORS	
	public CashDrawer() {
		super();
	}
	public CashDrawer(String cashAmount) {
		this();
		setCashAmount(cashAmount);
	}
	
//	CASH
	/**
	 * 
	 * @param cash
	 */
	public void addCash(BigDecimal cash) {
		// TODO - implement cashDrawer.addCash
		this.cashAmount = cashAmount.add(cash);
	}
	/**
	 * 
	 * @param cash
	 */
	public void removeCash(BigDecimal cash) {
		// TODO - implement cashDrawer.removeCash
		this.cashAmount = cashAmount.subtract(cash);
	}
	public BigDecimal getCashAmount() {
		return this.cashAmount;
	}
	public void setCashAmount(String cashAmount) {
		this.cashAmount = new BigDecimal(cashAmount);
	}
	
	public String toString() {
		// TODO - implement cashDrawer.toString
		return "$" + this.cashAmount;
	}

}