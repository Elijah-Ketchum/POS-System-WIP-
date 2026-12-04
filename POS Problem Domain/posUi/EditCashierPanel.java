package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class EditCashierPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;
	private JTextField textField_7;
	private JTextField textField_8;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 */
	public EditCashierPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Edit Cashier");
		lblNewLabel.setBounds(162, 55, 109, 21);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Number:");
		lblNewLabel_1.setBounds(66, 82, 58, 21);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Name:");
		lblNewLabel_1_1.setBounds(66, 106, 58, 21);
		add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Address:");
		lblNewLabel_1_2.setBounds(66, 130, 58, 21);
		add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("City:");
		lblNewLabel_1_3.setBounds(66, 154, 58, 21);
		add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Phone:");
		lblNewLabel_1_4.setBounds(66, 176, 58, 21);
		add(lblNewLabel_1_4);
		
		JLabel lblNewLabel_1_5 = new JLabel("Password:");
		lblNewLabel_1_5.setBounds(66, 199, 58, 21);
		add(lblNewLabel_1_5);
		
		JLabel lblNewLabel_1_6 = new JLabel("SSN:");
		lblNewLabel_1_6.setBounds(213, 87, 58, 21);
		add(lblNewLabel_1_6);
		
		textField = new JTextField();
		textField.setBounds(255, 89, 56, 14);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(127, 86, 56, 14);
		add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(127, 110, 56, 14);
		add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBounds(127, 134, 56, 14);
		add(textField_3);
		textField_3.setColumns(10);
		
		textField_4 = new JTextField();
		textField_4.setBounds(127, 158, 56, 14);
		add(textField_4);
		textField_4.setColumns(10);
		
		textField_5 = new JTextField();
		textField_5.setBounds(127, 186, 56, 14);
		add(textField_5);
		textField_5.setColumns(10);
		
		textField_6 = new JTextField();
		textField_6.setBounds(127, 203, 56, 14);
		add(textField_6);
		textField_6.setColumns(10);
		
		JLabel lblNewLabel_1_7 = new JLabel("State:");
		lblNewLabel_1_7.setBounds(213, 154, 30, 21);
		add(lblNewLabel_1_7);
		
		JLabel lblNewLabel_1_7_1 = new JLabel("Zip:");
		lblNewLabel_1_7_1.setBounds(296, 154, 30, 21);
		add(lblNewLabel_1_7_1);
		
		textField_7 = new JTextField();
		textField_7.setBounds(255, 158, 30, 14);
		add(textField_7);
		textField_7.setColumns(10);
		
		textField_8 = new JTextField();
		textField_8.setColumns(10);
		textField_8.setBounds(322, 158, 30, 14);
		add(textField_8);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button clicked");
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnSave.setBounds(111, 249, 68, 16);
		add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnCancel.setBounds(255, 250, 68, 16);
		add(btnCancel);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
