package posUi;

import posPD.Store;
import posTest.StoreTest;

public class PosStart {
	
	public static void main(String[] args) {
//		doProject_2_1();
//		doProject_2_2();
		doProject_2_3();
//		doProject_2_4();
	}
	
	private static void doProject_2_1() {
		/**
		 *	Tests the PD objects
		 *  Instantiates a store then creates the other objects, adding them to the
		 *	store.  Prints the store and its various collections of objects when done.
		 */
		
		System.out.println("Project 2.1 - POS - PD");
		System.out.println();
		
		//	Instantiate a new store object.
		Store myStore = new Store("1", "Poop-Mart");
		System.out.println("Ready to test Store: " + myStore.getName());
		System.out.println();
		
		/*	Instantiate / create the test object to test the store object,
		 *	(passed in as an argument)
		 */
		StoreTest storeTest = new StoreTest();
		
		/**
		 *	Test the ACs (acceptance criteria).
		 *	(Within these ACs, instantiates and associates other POS objects
		 *	related to the given store.)
		 */
		storeTest.doAcTest_1_1(myStore);
		
		storeTest.doAcTest_1_2(myStore);
		
		storeTest.doAcTest_1_3(myStore);
		
		storeTest.doAcTest_1_4(myStore);
		
		System.out.println();
	}
	
	private static void doProject_2_2() {
		/** Tests the DM (data management) objects.
		 * Instantiates a store objects and then loads it with data, read
		 * from a .CSV file, and subsequently and similarly, instantiates the other POS
		 * objects and adding them to the store. Prints the store and its verious
		 * collections of objects when done.
		 */
		
		System.out.println("Project 2.2 - POS - PD and Data Management");
		System.out.println();
		
		Store myStore = new Store();
		
		System.out.println("Ready to open Store");
		System.out.println();
		
		// Opening the store loads it with data from the DM object.
		myStore.openStore();
		
		// Print the store and all of its child POS objects to the console.
		StoreTest.printStore(myStore);
		System.out.println();
	}
	
	private static void doProject_2_3() {
		System.out.println("Project 2.3 - POS - UI");
		System.out.println();
		
		Store myStore = new Store();
		myStore.openStore();
		
		StoreTest.printStore(myStore);
		
		POSFrame.run(myStore);
	}
}
