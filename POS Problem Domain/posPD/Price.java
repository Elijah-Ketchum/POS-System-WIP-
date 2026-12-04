package posPD;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Price implements Comparable<Price> {

	private Item item;
	private BigDecimal price;
	private LocalDate effectiveDate;

//	CONSTRUCTOR
	public Price() {
		
	}
	/**
	 * 
	 * @param price
	 * @param effectiveDate
	 */
	public Price(Item item, String price, String effectiveDate) {
		setItem(item);
		setPrice(new BigDecimal(price));
		setEffectiveDate(effectiveDate);
		item.addPrice(this);
	}
	
//	ITEM
	public Item getItem() {
		return this.item;
	}
	public void setItem(Item item) {
		this.item = item;
	}
	
//	PRICE
	public BigDecimal getPrice() {
		return this.price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	
	/**
	 * 
	 * @param price
	 */
	public int compareTo(Price price) {
		return effectiveDate.compareTo(price.getEffectiveDate());
	}
	
//	EFFECTIVE DATE
	public LocalDate getEffectiveDate() {
		return this.effectiveDate;
	}
	public void setEffectiveDate(String date) {
		this.effectiveDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("M/d/yyyy"));
	}
	
	/**
	 * 
	 * @param date
	 */
	public Boolean isEffective(LocalDate date) {
		return (getEffectiveDate().compareTo(date) <= 0);
	}

//	CALCULATE AMOUNT
	/**
	 * 
	 * @param quantity
	 */
	public BigDecimal calcAmountForQty(int quantity) {
		return getPrice().multiply(new BigDecimal(quantity));
	}

//	TO STRING
	public String toString() {
		return "" + getPrice();
	}

}