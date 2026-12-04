package posPD;

import java.math.BigDecimal;

public class Cash extends Payment {

	public Cash() {
		// TODO - implement Cash.Cash
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param amount
	 * @param amtTendered
	 */
	public Cash(Sale mySale, String amount, String amtTendered) {
		setAmount(new BigDecimal(amount));
		setAmtTendered(new BigDecimal(amtTendered));
		mySale.addPayment(this);
		countsAsCash();
	}

	public Boolean countsAsCash() {
		return true;
	}

	public String toString() {
		// TODO - implement Cash.toString
		throw new UnsupportedOperationException();
	}

}