package posPD;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Item {

	private TreeMap<String, UPC> uPCs;
	private TreeSet<Price> prices;
	private ArrayList<SaleLineItem> saleLineItems;
	
	private TaxCategory taxCategory;
	private String number;
	private String description;

//	CONSTRUCTOR
	public Item() {
		uPCs			= new TreeMap<String, UPC>();
		prices			= new TreeSet<Price>();
		saleLineItems	= new ArrayList<SaleLineItem>();
	}
	/**
	 * 
	 * @param number
	 * @param description
	 */
	public Item(Store myStore, String number, String description, String taxCategory) {
		this();
		setNumber(number);
		setDesc(description);
		setTaxCat(myStore.findTaxCategoryByName(taxCategory));
		myStore.addItem(this);
	}
	
//	NUMBER
	public String getNumber() {
		return this.number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	
//	DESCRIPTION
	public String getDesc() {
		return this.description;
	}
	public void setDesc(String description) {
		this.description = description;
	}
	
//	TAX CATEGORY
	public TaxCategory getTaxCat() {
		return this.taxCategory;
	}
	public void setTaxCat(TaxCategory taxCat) {
		this.taxCategory = taxCat;
	}

//	PRICE
	/**
	 * 
	 * @param price
	 */
	public void addPrice(Price price) {
		if (price != null) {
			getPrices().add(price);
		}
	}
	/**
	 * 
	 * @param price
	 */
	public void removePrice(Price price) {
		prices.remove(price);
	}
	public TreeSet<Price> getPrices() {
		return this.prices;
	}
	/**
	 * 
	 * @param date
	 */
	public Price getPriceForDate(LocalDate date) {
		Price returnPrice = null;
		for (Price myPrice : getPrices()) {
			if (myPrice.isEffective(date)) {
				returnPrice = myPrice;
			}
		}
		return returnPrice;
	}
	
//	UPC
	public void addUPC(UPC upc) {
		if (upc != null) {
			uPCs.put(upc.getUPC(), upc);
		}
	}
	public void removeUPC(UPC upc) {
		uPCs.remove(upc.getUPC());
	}
	public String getUPC() {
		String upc = null;
		for (String i : uPCs.keySet()) {
			upc = i;
		}
		return upc;
	}
	public TreeMap<String, UPC> getUpcs() {
		return uPCs;
	}

//	TAX
	/**
	 * 
	 * @param date
	 */
	public BigDecimal getTaxRateForDate(LocalDate date) {
		return getTaxCat().getTaxRateForDate(date).getRate();
	}
	

// CALCULATE AMOUNT
	/**
	 * 
	 * @param date
	 * @param quantity
	 */
	public BigDecimal calcAmountForDateQty(LocalDate date, int quantity) {
		// TODO - implement Item.calcAmountForDateQty
		throw new UnsupportedOperationException();
	}

//	SALE LINE ITEM
	/**
	 * 
	 * @param saleLineItem
	 */
	public void addSaleLineItem(SaleLineItem saleLineItem) {
		if (saleLineItem != null) {
			getSaleLineItems().add(saleLineItem);
		}
	}
	/**
	 * 
	 * @param saleLineItem
	 */
	public void removeSaleLineItem(SaleLineItem saleLineItem) {
		saleLineItems.remove(saleLineItem);
	}
	public ArrayList<SaleLineItem> getSaleLineItems() {
		return this.saleLineItems;
	}
	
//	TO STRING
	public String toString() {
		
		return
			getNumber()	+ " " + 
			getDesc() +
			" Price:" + getPriceForDate(LocalDate.now()) +
			" Tax Rate:" + getTaxRateForDate(LocalDate.now()) + " " +
			getUPC();
	}
}