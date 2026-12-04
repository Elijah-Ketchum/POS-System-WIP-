package posPD;

import java.math.BigDecimal;

public class Payment {

	private BigDecimal amount;
	private BigDecimal amtTendered;
	
	public Payment() {
		
	}
	
	public Boolean countsAsCash() {
		// TODO - implement Payment.countsAsCash
		throw new UnsupportedOperationException();
	}
	
	public BigDecimal getAmount() {
		return this.amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	public BigDecimal getAmtTendered() {
		return this.amtTendered;
	}
	public void setAmtTendered(BigDecimal amtTendered) {
		this.amtTendered = amtTendered;
	}

}