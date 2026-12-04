package posUi;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import posPD.*;
import javax.swing.SwingConstants;

public class POSFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	
	private JFrame currentFrame;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void run(Store myStore) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					POSFrame theFrame = new POSFrame(myStore);
					theFrame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public POSFrame(Store theStore) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 450);
		
		currentFrame = this;
		
		setTitle("Point of Sale");
		
		// JMenuBar
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		// JMenu - Maintenance
		JMenu mnMaintenance = new JMenu("Maintenance");
		menuBar.add(mnMaintenance);
		
		// JMenuItem - Store
		JMenuItem mntmStore = new JMenuItem("Store");
		mntmStore.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Store\" Menu Item Clicked");
				
				/* TODO - make a function that does the following
				 * since we will be using these 3 lines a lot
				*/
				getContentPane().removeAll();
				getContentPane().add(new EditStorePanel(currentFrame, theStore));
				getContentPane().revalidate();
				// TODO - Store Edit Panel
				
			}
		});
		mnMaintenance.add(mntmStore);
		
		// JMenuItem - Cashiers
		JMenuItem mntmCashiers = new JMenuItem("Cashiers");
		mntmCashiers.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cashiers\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new EditCashierPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnMaintenance.add(mntmCashiers);
		
		// JMenuItem - Registers
		JMenuItem mntmRegisters = new JMenuItem("Registers");
		mntmRegisters.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Registers\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new ListRegisterPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnMaintenance.add(mntmRegisters);
		
		// JMenuItem - Items
		JMenuItem mntmItems = new JMenuItem("Items");
		mntmItems.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Items\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new ListItemPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnMaintenance.add(mntmItems);
		
		// JMenuItem - TaxCategories
		JMenuItem mntmTaxCategories = new JMenuItem("Tax Categories");
		mntmTaxCategories.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.out.println("\"Tax Categories\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new ListTaxCategoryPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnMaintenance.add(mntmTaxCategories);
		
		
		
		// JMenu - POS
		JMenu mnPOS = new JMenu("POS");
		menuBar.add(mnPOS);
		
		// JMenuItem - Login
		JMenuItem mntmLogin = new JMenuItem("Login");
		mntmLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Login\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new SessionStartPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnPOS.add(mntmLogin);
		
		
		
		// JMenu - Reports
		JMenu mnReports = new JMenu("Reports");
		menuBar.add(mnReports);
		
		// JMenuItem - DailySalesReport
		JMenuItem mntmDailySalesReport = new JMenuItem("Daily Sales");
		mntmDailySalesReport.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Daily Sales\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new ReportDailySalesPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnReports.add(mntmDailySalesReport);
	
		// JMenuItem - ItemSalesReport
		JMenuItem mntmItemSalesReport = new JMenuItem("Item Sales");
		mntmItemSalesReport.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Item Sales\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new ReportItemPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnReports.add(mntmItemSalesReport);
		
		// JMenuItem - CashierSalesReport
		JMenuItem mntmCashierSalesReport = new JMenuItem("Cashier Sales");
		mntmCashierSalesReport.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cashier Sales\" Menu Item Clicked");
				
				getContentPane().removeAll();
				getContentPane().add(new ReportCashierPanel(currentFrame, theStore));
				getContentPane().revalidate();
			}
		});
		mnReports.add(mntmCashierSalesReport);
		
		
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0,0));
		setContentPane(contentPane);
		
		// TODO - replace next 3 lines with "returnToPOSHome(currentFrame, theStore);"
		getContentPane().removeAll();
		getContentPane().add(new POSHomePanel(currentFrame, theStore));
		getContentPane().revalidate();
	}
	
	// USE THIS CODE TO RETURN TO POSHomePanel
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		getContentPane().removeAll();
		getContentPane().add(new POSHomePanel(currentFrame, theStore));
		getContentPane().revalidate();
	}
	
}
