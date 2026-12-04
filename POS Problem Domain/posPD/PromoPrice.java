package posPD;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PromoPrice extends Price {

	private LocalDate endDate;

//	CONSTRUCTORS
	public PromoPrice() {
		
	}
	/**
	 * 
	 * @param price
	 * @param effectiveDate
	 * @param endDate
	 */
	public PromoPrice(Item item, String price, String effectiveDate, String endDate) {
		setItem(item);
		setPrice(new BigDecimal(price));
		setEffectiveDate(effectiveDate);
		setEndDate(LocalDate.parse(endDate, DateTimeFormatter.ofPattern("M/d/yyyy")));
	}
	
	public LocalDate getEndDate() {
		return this.endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

//	IS EFFECTIVE
	/**
	 * 
	 * @param date
	 */
	public Boolean isEffective(LocalDate date) {
		if (date.isBefore(getEndDate())) {
			return true;
		}
		else {
			return false;
		}
	}

//	TO STRING
//	public String toString() {
//		// TODO - implement PromoPrice.toString
//		throw new UnsupportedOperationException();
//	}

}