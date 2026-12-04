package posPD;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class TaxRate implements Comparable<TaxRate>, Comparator<TaxRate> {

	private BigDecimal taxRate;
	private LocalDate effectiveDate;

	public TaxRate() {
		
	}
	/**
	 * 
	 * @param effectiveDate
	 * @param taxRate
	 */
	public TaxRate(String effectiveDate, BigDecimal taxRate) {
		setEffectiveDate(effectiveDate);
		setRate(taxRate);
	}
	
//	RATE
	public BigDecimal getRate() {
		return this.taxRate;
	}
	public void setRate(BigDecimal taxRate) {
		this.taxRate = taxRate;
	}
	
//	EFFECTIVE DATE
	public LocalDate getEffectiveDate() {
		return this.effectiveDate;
	}
	public void setEffectiveDate(LocalDate effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	public void setEffectiveDate(String effectiveDate) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
		this.effectiveDate = LocalDate.parse(effectiveDate, formatter);
	}
	/**
	 * 
	 * @param date
	 */
	public boolean isEffective(LocalDate aDate) {
		//	Is effective date before or equal to aDate?
		return (getEffectiveDate().compareTo(aDate) <= 0);
	}

//	COMPARATORS
	/**
	 * 
	 * @param taxRate
	 */
	public int compareTo(TaxRate taxRate) {
		return effectiveDate.compareTo(taxRate.getEffectiveDate());
	}
	public int compare(TaxRate t1, TaxRate t2) {
		return t1.compareTo(t2);
	}

	public String toString() {
		return getRate().toPlainString() + " : " + getEffectiveDate().format(DateTimeFormatter.ofPattern("dd/MM/yy"));
	}

}