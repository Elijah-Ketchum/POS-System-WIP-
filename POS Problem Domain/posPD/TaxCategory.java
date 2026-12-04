package posPD;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxCategory {

	private TreeSet<TaxRate> taxRates;
	private String category;
	private String date;

//	CONSTRUCTOR
	public TaxCategory() {
		taxRates = new TreeSet<TaxRate>();
	}
	/**
	 * 
	 * @param category
	 */
	public TaxCategory(String category, String tax, String date) {
		this();
		setCategory(category);
		TaxRate tr = new TaxRate(date, new BigDecimal(tax));
		addTaxRate(tr);
		setDate(date);
	}
	

//	CATEGORY
	public String getCategory() {
		return this.category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

//	TAX RATE
	public TreeSet<TaxRate> getTaxRates() {
		return taxRates;
	}
	/**
	 * 
	 * @param taxRate
	 */
	public void addTaxRate(TaxRate taxRate) {
		
		getTaxRates().add(taxRate);
	}
	/**
	 * 
	 * @param taxRate
	 */
	public void removeTaxRate(TaxRate taxRate) {
		getTaxRates().remove(taxRate);
	}
	/**
	 * 
	 * @param date
	 */
	public TaxRate getTaxRateForDate(LocalDate aDate) {
		
		for (TaxRate aTaxRate : getTaxRates()) {
			if (aTaxRate.isEffective(aDate)) {
				return aTaxRate;
			}
		}
		return null;
	}
	
//	DATE
	public String getDate() {
		return this.date;
	}
	public void setDate(String date) {
		this.date = date;
	}

//	TO STRING
	public String toString() {
		// TODO - implement TaxCategory.toString
		return getCategory();
	}

}