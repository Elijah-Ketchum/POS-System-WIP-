package posPD;
import java.util.*;
import java.time.LocalDate;
import java.time.ZoneId;
//import java.time.format.DateTimeFormatter;
//import java.util.Map.Entry;
import posDm.StoreDM;

public class Store {

	private TreeMap<String, TaxCategory> taxCategories;
	private TreeMap<String, Item> items;
	private TreeMap<String, UPC> upcs;
	private TreeMap<String, Register> registers;
	private TreeMap<String, Cashier> cashiers;
	private ArrayList<Session> sessions;
	
	private String number;
	private String name;

//	CONSTRUCTORS
	public Store() {
		taxCategories	= new TreeMap<String, TaxCategory>();
		items			= new TreeMap<String, Item>();
		upcs 			= new TreeMap<String, UPC>();
		registers		= new TreeMap<String, Register>();
		cashiers			= new TreeMap<String, Cashier>();
		sessions			= new ArrayList<Session>();
	}
	/**
	 * 
	 * @param number
	 * @param name
	 */
	public Store(String number, String name) {
		this();
		setNumber(number);
		setName(name);
	}
	
	/**
	 * Loads the store.
	 */
	public void openStore() {
		StoreDM.loadStore(this);
	}

//	ITEM
	/**
	 * 
	 * @param item
	 */
	public void addItem(Item item) {
		if (item != null) {
			items.put(item.getNumber(), item);
		}
	}
	/**
	 * 
	 * @param item
	 */
	public void removeItem(Item item) {
		items.remove(item.getNumber());
	}
	public TreeMap<String, Item> getItems() {
		return this.items;
	}
	public void setItems(TreeMap<String, Item> items) {
		this.items = items;
	}

//	UPC	
	/**
	 * 
	 * @param upc
	 */
	public void addUPC(UPC upc) {
		upcs.put(upc.getUPC(), upc);
	}
	/**
	 * 
	 * @param upc
	 */
	public void removeUPC(UPC upc) {
		upcs.remove(upc.getUPC());
	}
	public TreeMap<String, UPC> getUpcs() {
		return this.upcs;
	}
	public void setUpcs(TreeMap<String, UPC> upcs) {
		this.upcs = upcs;
	}

//	REGISTER
	/**
	 * 
	 * @param register
	 */
	public void addRegister(Register register) {
		if (register != null) {
			getRegisters().put(register.getNumber(), register);
		}
	}
	/**
	 * 
	 * @param register
	 */
	public void removeRegister(Register register) {
		registers.remove(register.getNumber());
	}
	public TreeMap<String, Register> getRegisters() {
		return this.registers;
	}
	public void setRegisters(TreeMap<String, Register> registers) {
		this.registers = registers;
	}

//	CASHIER
	/**
	 * 
	 * @param cashier
	 */
	public void addCashier(Cashier cashier) {
		if (cashier != null) {
			getCashiers().put(cashier.getNumber(), cashier);
		}
	}
	/**
	 * 
	 * @param cashier
	 */
	public void removeCashier(Cashier cashier) {
		getCashiers().remove(cashier.getNumber());
	}
	public TreeMap<String, Cashier> getCashiers() {
		return this.cashiers;
	}
	public void setCashiers(TreeMap<String, Cashier> cashiers) {
		this.cashiers = cashiers;
	}

//	TAX CATEGORY
	/**
	 * 
	 * @param taxCategory
	 */
	public void addTaxCategory(TaxCategory taxCategory) {
		if (taxCategory != null) {
			taxCategories.put(taxCategory.getCategory(), taxCategory);
		}
	}
	/**
	 * 
	 * @param taxCategory
	 */
	public void removeTaxCategory(TaxCategory taxCategory) {
		taxCategories.remove(taxCategory);
	}
	public TreeMap<String, TaxCategory> getTaxCategories() {
		return this.taxCategories;
	}
	public void setTaxCategories(TreeMap<String, TaxCategory> taxCategories) {
		this.taxCategories = taxCategories;
	}
	
	public boolean isTaxCatUsed(TaxCategory taxCat) {
		boolean isUsed = false;
		
		
		for (Item anItem : getItems().values()) {
			TaxCategory aTaxCat = anItem.getTaxCat();
			if (taxCat.getCategory().compareTo(aTaxCat.getCategory()) == 0) {
				isUsed = true;
				break;
			}
		}
		return isUsed;
	}
	

//	SESSION
	/**
	 * 
	 * @param session
	 */
	public void addSession(Session session) {
		if (session != null) {
			getSessions().add(session);
		}
	}
	/**
	 * 
	 * @param session
	 */
	public void removeSession(Session session) {
		sessions.remove(session);
	}
	public ArrayList<Session> getSessions() {
		return this.sessions;
	}
	public void setSessions(ArrayList<Session> sessions) {
		this.sessions = sessions;
	}
	
//	FIND
	/**
	 * 
	 * @param number
	 */
	public Register findRegisterForNumber(String number) {
		if (number.length() > 0) {
			return getRegisters().get(number);
		}
		else {
			return null;
		}
	}
	/**
	 * 
	 * @param upc
	 */
	public Item findItemForUPC(String upc) {
		// TODO - implement Store.findItemForUPC
		throw new UnsupportedOperationException();
	}
	/**
	 * 
	 * @param number
	 */
	public Item findItemForNumber(String number) {
		if (number.length() > 0) {
			return getItems().get(number);
		}
		else {
			return null;
		}
	}
	/**
	 * 
	 * @param number
	 */
	public Cashier findCashierForNumber(String number) {
		if (number.length() > 0) {
			return getCashiers().get(number);
		}
		else {
			return null;
		}
	}
	/**
	 * 
	 * @param category
	 */
	public TaxCategory findTaxCategoryByName(String category) {
		if (category.length() > 0) {
			return taxCategories.get(category);
		}
		else {
			return null;
		}
	}
	
//	NUMBER
	public String getNumber() {
		return this.number;
	}
	public void setNumber(String number) {
		this.number = number;
	}

//	NAME
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
//	public String[] getItemList() {
//		String[] itemList = new String[getItems().entrySet().size()];
//		int i = 0;
//		for (Entry<String, Item> entry : getItems().entrySet()) {
//			itemList[i] = (entry.getValue().getDescription());
//			i++;
//		}
//		return itemList;
//	}
	
	public ArrayList<Session> getSessionsForDate(LocalDate myDate) {
		ArrayList<Session> sessionList = new ArrayList<Session>();
		for (Session mySession : getSessions()) {
			
			System.out.println("session start date/time: " + mySession.getStartDateTime());
			if (mySession.getStartDate().equals(myDate)) {
				sessionList.add(mySession);
			}
		}
		return sessionList;
	}
	
//	Calendar to local date
	public static LocalDate convertCalendarDateToLocalDate(Calendar calendarDate) {
		
		LocalDate returnLocalDate = null;
		
		TimeZone theTimeZone = calendarDate.getTimeZone();
		ZoneId timeZoneId = ((theTimeZone == null) ? ZoneId.systemDefault() : theTimeZone.toZoneId());
		
		returnLocalDate = LocalDate.ofInstant(calendarDate.toInstant(), timeZoneId);
		
		return returnLocalDate;
	}

//	TO STRING
	public String toString() {
		return getName();
	}

}