package posDm;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;

import posPD.*;

public class StoreDM {
	
	/**
	 * loadStore(store) looks for data in the file with a given name.
	 * 
	 * @param store
	 */
	public static void loadStore(Store theStore) {
		
		String filePath = "StoreData.csv";
		String lineIn = null;
		String tokens[];
		String dataType = "";
		Session currentSession = null;
		Sale currentSale = null;
		
		try {
			//FileReader reads text files in the default encoding.
			FileReader theFileReader = new FileReader(filePath);
			BufferedReader theBufferedReader = new BufferedReader(theFileReader);
			
			while ((lineIn = theBufferedReader.readLine()) != null) {
				tokens = lineIn.split(",");
				dataType = tokens[0];
				
				if (dataType.equals("Store")) {
					
					/**
					 * What each parameter means:
					 * 
					 * setName(name)
					 */
					theStore.setName(tokens[1]);
					
				} else if (dataType.equals("TaxCategory")) {
					
					/**
					 * What each parameter means:
					 * 
					 * setCategory(category)
					 * setRate(taxRate)
					 * setEffectiveDate(effectiveDate)
					 */
					TaxCategory tc = new TaxCategory();
					tc.setCategory(tokens[1]);
					
					TaxRate tr = new TaxRate();
					tr.setRate(new BigDecimal(tokens[2]));
					tr.setEffectiveDate(tokens[3]);
					
					tc.addTaxRate(tr);
					theStore.addTaxCategory(tc);
					
					
				} else if (dataType.equals("Cashier")) {
					
					/**
					 * What each parameter means:
					 * 
					 * Person(name, address, city, state, zip, phone, sSN)
					 * Cashier(person, number, password)
					 */
					Person storePerson = new Person(tokens[2], tokens[4], tokens[5], tokens[6], tokens[7], tokens[8], tokens[3]);
					Cashier storeCashier = new Cashier(storePerson, tokens[1], tokens[9]);
					
					theStore.addCashier(storeCashier);
					
				} else if (dataType.equals("Item")) {
					
					/**
					 * What each parameter means:
					 * 
					 * Item(store, number, description, taxCategory)
					 * UPC(store, upc)
					 * Price(item, price, effectiveDate)
					 */
					Item storeItem = new Item(theStore, tokens[1], tokens[3], tokens[4]);
					UPC storeUPC = new UPC(storeItem, tokens[2]);
					Price itemPrice = new Price(storeItem, tokens[5], tokens[6]);
					storeItem.addUPC(storeUPC);
					storeItem.addPrice(itemPrice);
					theStore.addUPC(storeUPC);
					
					// Is there also a PromoPrice on the end of this item?
					if (tokens.length > 7) {
						PromoPrice promoPrice = new PromoPrice(storeItem, tokens[7], tokens[8], tokens[9]);
						storeItem.addPrice(promoPrice);
					}
					
				} else if (dataType.equals("Register")) {
					
					/**
					 * What each parameter means:
					 * 
					 * Register(store, number)
					 */
					new Register(theStore, tokens[1]);
					
				} else if (dataType.equals("Session")) {
					
					/**
					 * What each parameter means:
					 * 
					 * Session(store, cashier, register)
					 */
					currentSession = new Session(theStore, tokens[1], tokens[2]);
					
				} else if (dataType.equals("Sale")) {
					
					/**
					 * What each parameter means:
					 * 
					 * Sale(session, taxFree)
					 */
					currentSale = new Sale(currentSession, tokens[1]);
					
				} else if (dataType.equals("SaleLineItem")) {
					
					/**
					 * What each parameter means:
					 * 
					 * SaleLineItem(store, sale, itemNumber, quantity)
					 */
					new SaleLineItem(theStore, currentSale, tokens[1], tokens[2]);
					
				} else if (dataType.equals("Payment")) {
					
					/**
					 * What each parameter means:
					 * 
					 * Cash(sale, amount, amtTendered)
					 * Check(sale, amount, accNumber, routingNumber, checkNumber)
					 * Credit(sale, amount, cardType, accNumber, expireDate)
					 */
					if (tokens[1].equals("Cash")) {
						new Cash(currentSale, tokens[2], tokens[3]);
						
					} else if (tokens[1].equals("Check")) {
						new Check(currentSale, tokens[2], tokens[4], tokens[5], tokens[3]);
						
					} else if (tokens[1].equals("Credit")) {
						new Credit(currentSale, tokens[2], tokens[4], tokens[5], tokens[6]);
						
					}
				}
			}
			
//			for (Session session : theStore.getSessions()) {
//				session.setEndCash(session.getTotalCash());
//			}
			
			theBufferedReader.close();
			
		} catch (FileNotFoundException e) {
			System.out.println("Cannot open file: " + filePath);
			System.exit(-1);
			
		} catch (IOException e) {
			System.out.println("Error while reading file: " + filePath);
			System.exit(-1);
		}
		
		
	}
}
