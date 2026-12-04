package posUi;

import javax.swing.JPanel;

import posPD.Store;

import javax.swing.JLabel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JList;

public class EditItemPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNum;
	private JTextField textFieldDesc;
	private JTextField textFieldTaxCat;

	/**
	 * Create the panel.
	 */
	public EditItemPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblHeader = new JLabel("ItemEdit");
		lblHeader.setBounds(124, 21, 48, 14);
		add(lblHeader);
		
		JLabel lblItemNum = new JLabel("Item Number:");
		lblItemNum.setBounds(35, 76, 78, 14);
		add(lblItemNum);
		
		JLabel lblDesc = new JLabel("Description");
		lblDesc.setBounds(35, 139, 90, 14);
		add(lblDesc);
		
		JLabel lblTaxCat = new JLabel("Tax Category");
		lblTaxCat.setBounds(35, 200, 78, 14);
		add(lblTaxCat);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button clicked");
				
				// get text fields
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnSave.setBounds(25, 267, 88, 22);
		add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnCancel.setBounds(124, 267, 88, 22);
		add(btnCancel);
		
		JButton btnAddPrice = new JButton("Add");
		btnAddPrice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Add Price\" Button clicked");
			}
		});
		btnAddPrice.setBounds(247, 267, 58, 22);
		add(btnAddPrice);
		
		JButton btnEditPrice = new JButton("Edit");
		btnEditPrice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Edit Price\" Button clicked");
			}
		});
		btnEditPrice.setBounds(308, 267, 58, 22);
		add(btnEditPrice);
		
		JButton btnDeletePrice = new JButton("Delete");
		btnDeletePrice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Delete Price\" Button clicked");
			}
		});
		btnDeletePrice.setBounds(369, 267, 71, 22);
		add(btnDeletePrice);
		
		JButton btnDeleteUPC = new JButton("Delete");
		btnDeleteUPC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Delete UPC\" Button clicked");
			}
		});
		btnDeleteUPC.setBounds(329, 93, 71, 22);
		add(btnDeleteUPC);
		
		JButton btnEditUPC = new JButton("Edit");
		btnEditUPC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Edit UPC\" Button clicked");
			}
		});
		btnEditUPC.setBounds(268, 93, 58, 22);
		add(btnEditUPC);
		
		JButton btnAddUPC = new JButton("Add");
		btnAddUPC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Add UPC\" Button clicked");
			}
		});
		btnAddUPC.setBounds(207, 93, 58, 22);
		add(btnAddUPC);
		
		textFieldNum = new JTextField();
		textFieldNum.setBounds(116, 77, 56, 14);
		add(textFieldNum);
		textFieldNum.setColumns(10);
		
		textFieldDesc = new JTextField();
		textFieldDesc.setBounds(103, 140, 56, 14);
		add(textFieldDesc);
		textFieldDesc.setColumns(10);
		
		textFieldTaxCat = new JTextField();
		textFieldTaxCat.setBounds(103, 201, 56, 14);
		add(textFieldTaxCat);
		textFieldTaxCat.setColumns(10);
		
		JList list = new JList();
		list.setBounds(259, 142, 107, 80);
		add(list);
		
		JList listUPC = new JList();
		listUPC.setBounds(247, 24, 135, 48);
		add(listUPC);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
