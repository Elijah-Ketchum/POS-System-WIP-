package posPD;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class Session {

//	VARIABLES
	private ArrayList<Sale> sales;

	private Cashier cashier;
	private Register register;
	private LocalDate startDate;
	private LocalDateTime startDateTime;
	private LocalDateTime endDateTime;
	private BigDecimal startCash;
	private BigDecimal endCash;

//	CONSTRUCTORS
	public Session() {
		sales = new ArrayList<Sale>();
		setStartDateTime(LocalDateTime.now());
		startCash = new BigDecimal("0.00");
		endCash = new BigDecimal("0.00");
	}
	/**
	 * 
	 * @param myStore
	 * @param cashier
	 * @param register
	 */
	public Session(Store store, Cashier cashier, Register register) {
		this();
		setCashier(cashier);
		setRegister(register);
		store.addSession(this);
		cashier.addSession(this);
	}
	public Session(Store store, String cashierNum, String registerNum) {
		this();
		setCashier(store.findCashierForNumber(cashierNum));
		setRegister(store.findRegisterForNumber(registerNum));
		store.addSession(this);
		cashier.addSession(this);
	}
	
//	START DATE
	public LocalDate getStartDate() {
		return this.startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	
//	START DATE TIME
	public LocalDateTime getStartDateTime() {
		return this.startDateTime;
	}
	public void setStartDateTime(LocalDateTime startDateTime) {
		this.startDateTime = startDateTime;
	}
	
//	END DATE TIME
	public LocalDateTime getendDateTime() {
		return this.endDateTime;
	}
	public void setEndDate(LocalDateTime endDateTime) {
		this.endDateTime = endDateTime;
	}
	
//	SALE
	/**
	 * 
	 * @param sale
	 */
	public void addSale(Sale sale) {
		if (sale != null) {
			getSales().add(sale);
		}
	}
	/**
	 * 
	 * @param sale
	 */
	public void removeSale(Sale sale) {
		sales.remove(sale);
	}
	public ArrayList<Sale> getSales() {
		return this.sales;
	}
	
//	CASHIER
	public Cashier getCashier() {
		return this.cashier;
	}
	public void setCashier(Cashier cashier) {
		this.cashier = cashier;
	}
	
//	REGISTER
	public Register getRegister() {
		return this.register;
	}
	public void setRegister(Register register) {
		this.register = register;
	}
	
//	COMPARE
	public int compareTo(Session session) {
		return (getStartDateTime().compareTo(session.getStartDateTime()));
	}
	public int compare(Session session1, Session session2) {
		return session1.compareTo(session2);
	}

//	CASH
	public BigDecimal getStartCash() {
		return startCash;
	}
	public void setStartCash(BigDecimal startCash) {
		this.startCash = startCash;
	}
	
	public BigDecimal getEndCash() {
		return endCash;
	}
	public void setEndCash(BigDecimal endCash) {
		this.endCash = endCash;
	}
	
	public BigDecimal getTotalCash() {
		// TODO - implement Session.getTotalCash
		throw new UnsupportedOperationException();
	}
	
	/**
	 * 
	 * @param cash
	 */
	public BigDecimal calcCashCountDiff(BigDecimal cash) {
		// TODO - implement Session.calcCashCountDiff
		throw new UnsupportedOperationException();
	}
	
	public String toString() {
		return "Session : Cashier :" + getCashier().getPerson().getName()
			+ " Register :" + getRegister().getNumber()
			+ " Date : " + LocalDateTime.now().atZone(ZoneId.of("America/Chicago")).format(DateTimeFormatter.ofPattern("E MMM dd HH:mm:ss z yyyy"));
	}

}