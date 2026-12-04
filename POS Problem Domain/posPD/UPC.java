package posPD;

public class UPC {

	private Item item;
	private String uPC;

//	CONSTRUCTOR
	public UPC() {
		
	}
	/**
	 * 
	 * @param upc
	 */
	public UPC(Item item, String upc) {
		setItem(item);
		setUPC(upc);
		item.addUPC(this);
	}
	
//	GETTER
	public String getUPC() {
		return uPC;
	}
	public void setUPC(String upc) {
		this.uPC = upc;
	}
	
	public String getItem() {
		return item.getDesc();
	}
	public void setItem(Item item) {
		this.item = item;
	}

//	TO STRING
	public String toString() {
		// TODO - implement UPC.toString
		return "" + item;
	}
	
}