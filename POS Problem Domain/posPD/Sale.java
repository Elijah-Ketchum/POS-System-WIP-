package posPD;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Sale {

	private ArrayList<SaleLineItem> saleLineItems;
	private ArrayList<Payment> payments;
	
	private LocalDateTime dateTime;
	private Boolean taxFree;
	private Session session;
	private BigDecimal total;

	public Sale() {
		setDateTime(LocalDateTime.now());
		saleLineItems	= new ArrayList<SaleLineItem>();
		payments		= new ArrayList<Payment>();
		setIsTaxFree(false);
	}
	/**
	 * 
	 * @param taxFree
	 */
	public Sale(Session mySession, String taxFree) {
		this();
		setIsTaxFree(taxFree.equals("Y"));
		mySession.addSale(this);
		setSession(mySession);
	}
	
//	TOTAL
	public BigDecimal getTotal() {
		return this.total;
	}
	public void setTotal(BigDecimal total) {
		this.total = total;
	}
	
//	TAX FREE
	public Boolean getIsTaxFree() {
		return this.taxFree;
	}
	public void setIsTaxFree(boolean taxFree) {
		this.taxFree = taxFree;
	}
	
//	DATE TIME
	public LocalDateTime getDateTime() {
		return this.dateTime;
	}
	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

//	ADD/REMOVE PAYMENT
	/**
	 * 
	 * @param payment
	 */
	public void addPayment(Payment payment) {
		getPayments().add(payment);
	}
	/**
	 * 
	 * @param payment
	 */
	public void removePayment(Payment payment) {
		// TODO - implement Sale.removePayment
		throw new UnsupportedOperationException();
	}
	public ArrayList<Payment> getPayments() {
		return this.payments;
	}
	
//	SALE LINE ITEM
	/**
	 * 
	 * @param sli
	 */
	public void addSaleLineItem(SaleLineItem sli) {
		getSaleLineItems().add(sli);
		sli.setSale(this);
	}
	/**
	 * 
	 * @param sli
	 */
	public void removeSaleLineItem(SaleLineItem sli) {
		// TODO - implement Sale.removeSaleLineItem
		throw new UnsupportedOperationException();
	}
	public ArrayList<SaleLineItem> getSaleLineItems() {
		return this.saleLineItems;
	}

//	PAYMENTS
	public BigDecimal calcTotal() {
		if (taxFree) {
			this.total = calcSubTotal();			
		}
		else {
			this.total = calcSubTotal().add(calcTax());
		}
		return getTotal();
	}
	
	public BigDecimal calcSubTotal() {
		BigDecimal subTotal = BigDecimal.ZERO;
		for (SaleLineItem sli : saleLineItems) {
			subTotal = subTotal.add(sli.calcSubTotal());
		}
		return subTotal;
	}
	
	public BigDecimal calcTax() {
		BigDecimal tax = BigDecimal.ZERO;
		for (SaleLineItem sli : saleLineItems ) {
			tax = tax.add(sli.calcTax());
		}
		
		return tax;
	}
	
	public BigDecimal getTotalPayments() {
		BigDecimal totalPayments = BigDecimal.ZERO;
		for (Payment payment : payments) {
			if (payment.getAmount() != null) {
				totalPayments = totalPayments.add(payment.getAmount());
			}
			
		}
		return totalPayments;
	}
	
	public Boolean isPaymentEnough() {
		return getTotalPayments().doubleValue() >= calcTotal().doubleValue();
	}
	
	/**
	 * 
	 * @param amtTendered
	 */
	public BigDecimal calcAmountForPayment(BigDecimal amtTendered) {
		return calcTotal().subtract(amtTendered);
	}
	
	public BigDecimal calcChange() {
		BigDecimal change = calcAmtTendered().subtract(calcTotal());
		
		return change;
	}
	
	public BigDecimal calcAmtTendered() {
		BigDecimal amtTendered = BigDecimal.ZERO;
		for (Payment payment : payments) {
			if (payment.getAmtTendered() != null) {
				amtTendered = amtTendered.add(payment.getAmtTendered());
			}
		}
		return amtTendered;
	}
	
//	SESSION
	public Session getSession() {
		return this.session;
	}
	public void setSession(Session session) {
		this.session = session;
	}

	public String toString() {
		String newLine = "\n";
		String sliString = "";
		
		for (SaleLineItem sli : getSaleLineItems()) {
			sliString += "	" + sli.toString() + newLine;
		}
		
		return "	Sale : SubTotal = " + calcSubTotal()
			+ " Tax = " + calcTax()
			+ " Total = " + calcTotal()
			+ " Payment = " + getTotalPayments()
			+ " Change = " + calcChange()
			+ newLine
			+ sliString;
	}

}