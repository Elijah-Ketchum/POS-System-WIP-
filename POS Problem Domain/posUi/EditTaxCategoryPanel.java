package posUi;

import javax.swing.JPanel;

import posPD.Store;
import posPD.TaxCategory;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EditTaxCategoryPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;

	/**
	 * Create the panel.
	 * @param b 
	 * @param taxCategory 
	 * @param myStore 
	 * @param currentFrame 
	 */
	public EditTaxCategoryPanel(JFrame currentFrame, Store myStore, TaxCategory taxCategory, boolean isAdd) {
		setLayout(null);
		
		JLabel lblCategory = new JLabel("Category");
		lblCategory.setBounds(48, 97, 62, 11);
		add(lblCategory);
		
		textField = new JTextField();
		textField.setBounds(114, 97, 56, 14);
		add(textField);
		textField.setColumns(10);
		
		JLabel lblHeader = new JLabel("Tax Category Edit");
		lblHeader.setBounds(182, 43, 107, 26);
		add(lblHeader);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button Clicked");
			}
		});
		btnSave.setBounds(104, 235, 68, 16);
		add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button Clicked");
				returnToPOSHome(currentFrame, myStore);
			}
		});
		btnCancel.setBounds(276, 235, 68, 16);
		add(btnCancel);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Add\" Button Clicked");
			}
		});
		btnAdd.setBounds(210, 168, 68, 16);
		add(btnAdd);
		
		JButton btnEdit = new JButton("Edit");
		btnEdit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Edit\" Button Clicked");
			}
		});
		btnEdit.setBounds(288, 168, 53, 16);
		add(btnEdit);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Delete\" Button Clicked");
			}
		});
		btnDelete.setBounds(351, 168, 77, 16);
		add(btnDelete);
		
		JList list = new JList();
		list.setBounds(232, 80, 141, 60);
		add(list);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}
}
