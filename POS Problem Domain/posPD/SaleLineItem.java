package posPD;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class SaleLineItem {

	private Sale sale;
	private Item item;
	private String itemNumber;
	private int quantity;

	public SaleLineItem() {
		
	}

	/**
	 * 
	 * @param sale
	 * @param item
	 * @param quantity
	 */
	public SaleLineItem(Store myStore, Sale sale, String itemNumber, String quantity) {
		setQuantity(Integer.parseInt(quantity));
		setItem(myStore.findItemForNumber(itemNumber));
		sale.addSaleLineItem(this);
		getItem().addSaleLineItem(this);
		setSale(sale);
	}
	
//	ITEM
	public Item getItem() {
		return this.item;
	}
	public void setItem(Item item) {
		this.item = item;
	}
	
//	SALE
	public void setSale(Sale sale) {
		this.sale = sale;
	}
	
//	QUANTITY
	public int getQuantity() {
		return this.quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

//	CALC
	public BigDecimal calcSubTotal() {
		BigDecimal qty = BigDecimal.valueOf(getQuantity());
		BigDecimal subTotal = getItem().getPriceForDate(LocalDate.now()).getPrice().multiply(qty);
		return subTotal;
		
	}

	public BigDecimal calcTax() {
		BigDecimal tax = getItem().getTaxRateForDate(LocalDate.now());
		return tax;
	}

	public String toString() {
		return "   " + getItem().getNumber() + " "
			+ getItem().getDesc() + " "
			+ getQuantity() + "@$"
			+ getItem().getPriceForDate(LocalDate.now()) + " "
			+ LocalDateTime.now().atZone(ZoneId.of("America/Chicago")).format(DateTimeFormatter.ofPattern("E MMM dd HH:mm:ss z yyyy"))
			+ " $" + calcSubTotal();
	}

}