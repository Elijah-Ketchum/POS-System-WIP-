package posTest;

import java.math.BigDecimal;
import java.util.Map.Entry;

import posPD.*;

public class StoreTest {

/**	2.1 AC 1
 * Create and output store with 3 items with Tax Category, UPC, and Price for each
*/	
	public void doAcTest_1_1(Store myStore) {
//	VARIABLES
		TaxCategory myTaxCat1;
		TaxCategory myTaxCat2;
		Item        myItem1;
		Item        myItem2;
		Item			myItem3;
		UPC         myUpc1;
		UPC         myUpc2;
		UPC         myUpc3;
		Price       myPrice;
		
		System.out.println("===========================================================");
		System.out.println(" P.O.S. A.C. 1.1 - Items With Tax Category, UPC, and Price ");
		System.out.println("===========================================================");

//	CREATE TAX CATEGORY
		myTaxCat1 = new TaxCategory("Food/Drink", "0.07", "2025-01-01");
		myStore.addTaxCategory(myTaxCat1);
		
		myTaxCat2 = new TaxCategory("Toy", "0.09", "2025-01-01");
		myStore.addTaxCategory(myTaxCat2);
		
//	ADD ITEM 1
		myItem1 = new Item(myStore, "0001", "Poop Lego Set", "Toy");
		myUpc1 = new UPC(myItem1, "00000001");
		myStore.addUPC(myUpc1);
		myPrice = new Price(myItem1, "49.99", "2025-01-01");
		
//	ADD ITEM 2
		myItem2 = new Item(myStore, "0002", "Dr Pooper", "Food/Drink");
		myUpc2 = new UPC(myItem2, "00000002");
		myStore.addUPC(myUpc2);
		myPrice = new Price(myItem2, "23.99", "2025-01-01");
		
//	ADD ITEM 3
		myItem3 = new Item(myStore, "0003", "Whoopie Coushin", "Toy");
		myUpc3 = new UPC(myItem3, "00000003");
		myStore.addUPC(myUpc3);
		myPrice = new Price(myItem3, "8.95", "2025-01-01");
		
//	PRINT STORE INFO
		System.out.println(myStore);	
		
//	PRINT ITEM INFO
		System.out.println(myItem1);
		System.out.println(myItem2);
		System.out.println(myItem3);
		
	}

/**	2.1 AC 2
 * Create store with 3 cashiers and output store and cashier data
*/
	public void doAcTest_1_2(Store myStore) {
		System.out.println("=================================================");
		System.out.println(" P.O.S. A.C. 1.2 - Data for Store and 3 Cashiers ");
		System.out.println("=================================================");
		
//	VARIABLES
		Person myPerson1;
		Person myPerson2;
		Person myPerson3;
		
		Cashier	myCashier1;
		Cashier	myCashier2;
		Cashier	myCashier3;
		
//	DEFINE CASHIER WITH PERSON, ID NUMBER, AND PASSWORD
		myPerson1 = new Person("Poopy Buttman", "67 Poop Drive", "Poop City", "Poo York", "67676", "676-767-6767", "676-76-7676");
		myCashier1 = new Cashier(myPerson1, "1", "poopFart67");
		myStore.addCashier(myCashier1);
		
		myPerson2 = new Person("Farty Hearty", "84 Fart Lane", "Poop City", "Poo York", "67676", "412-476-6767", "346-56-3686");
		myCashier2 = new Cashier(myPerson2, "2", "f4rt-P00p");
		myStore.addCashier(myCashier2);
		
		myPerson3 = new Person("Pippy P. Poopypants", "3.14 Smarty Pants Boulevard", "Piqua", "Ohio", "45356", "N/A", "830-58-5468");	// doesn't own a phone
		myCashier3 = new Cashier(myPerson3, "3", "T1ppy_T1nkl3tr0us3rs");
		myStore.addCashier(myCashier3);
		
//	PRINT CASHIER INFO
		System.out.println(myCashier1);
		System.out.println(myCashier2);
		System.out.println(myCashier3);
		
	}

/**	2.1 AC 3
 * Create store with 2 registers (with cash drawer)
*/
	public void doAcTest_1_3(Store myStore) {
		System.out.println("==================================================");
		System.out.println(" P.O.S. A.C. 1.3 - Data About Store and Registers ");
		System.out.println("==================================================");
		
		new Register(myStore, "1");
		new Register(myStore, "2");
		
		for (Register aRegister : myStore.getRegisters().values()) {
			System.out.println(aRegister.toString());
		}
		
	}

/**	2.1 AC 4
 * Create session (with register and cashier), Sale with 2 Sale Line Items with quantity, and Item (with Prices and Tax Categories/Rates)
*/
	public void doAcTest_1_4(Store myStore) {
		System.out.println("===========================================================================");
		System.out.println(" P.O.S. A.C. 1.4 - Session, Sale, Sale Line Items with quantity, and Items ");
		System.out.println("===========================================================================");
		
//	Create session and add to store
		Register myRegister = myStore.findRegisterForNumber("1");
		Cashier  myCashier  = myStore.findCashierForNumber("1");
		Session  mySession  = new Session(myStore, myCashier, myRegister);;
		
//	Create Sale and add to session
		Sale mySale = new Sale(mySession, "N");
		
//	Create SLIs
		//	QUANTITY DOESN'T WORK
		SaleLineItem sli1 = new SaleLineItem(myStore, mySale, "0001", "1");
		SaleLineItem sli2 = new SaleLineItem(myStore, mySale, "0002", "2");
	
//	PRINT SESSION INFO
		System.out.println(mySale);
		
	}
	
//	2.2
	public static void printStore(Store myStore) {
		System.out.println(myStore);
		System.out.println("==============");
		System.out.println("Cashiers");
		System.out.println("==============");
		for (Cashier cashier : myStore.getCashiers().values()) {
			System.out.println(cashier.getPerson().getName());
		}
		
		System.out.println("==============");
		System.out.println("Registers");
		System.out.println("==============");
		for (Entry<String, Register> entry : myStore.getRegisters().entrySet()) {
			System.out.println(entry.getValue().getNumber());
		}
		
		System.out.println("==============");
		System.out.println("Items");
		System.out.println("==============");
		for (Item item : myStore.getItems().values()) {
			System.out.println(item);
		}
		
		System.out.println("==============");
		System.out.println("Sessions");
		System.out.println("==============");
		for (Session session : myStore.getSessions()) {
			System.out.println(session);
			BigDecimal totalSellMoney = BigDecimal.ZERO;
			for (Sale sale : session.getSales()) {
				totalSellMoney = totalSellMoney.add(sale.calcTotal());
			}
			System.out.println("Total : " + totalSellMoney);
			for (Sale sale : session.getSales()) {
				System.out.println(sale);
			}
		}
	}
}
