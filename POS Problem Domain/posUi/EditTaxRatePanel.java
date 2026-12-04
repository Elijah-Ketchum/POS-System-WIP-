package posUi;

import javax.swing.JPanel;
import javax.swing.JTextField;

import posPD.Store;

import javax.swing.JLabel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class EditTaxRatePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldTaxRate;
	private JTextField textFieldDate;

	/**
	 * Create the panel.
	 */
	public EditTaxRatePanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		textFieldTaxRate = new JTextField();
		textFieldTaxRate.setBounds(147, 120, 56, 14);
		add(textFieldTaxRate);
		textFieldTaxRate.setColumns(10);
		
		textFieldDate = new JTextField();
		textFieldDate.setBounds(147, 158, 56, 14);
		add(textFieldDate);
		textFieldDate.setColumns(10);
		
		JLabel lblRate = new JLabel("Rate:");
		lblRate.setBounds(74, 124, 30, 8);
		add(lblRate);
		
		JLabel lblHeader = new JLabel("Edit Tax Rate");
		lblHeader.setBounds(145, 57, 75, 16);
		add(lblHeader);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnSave.setBounds(74, 212, 68, 16);
		add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnCancel.setBounds(201, 213, 68, 16);
		add(btnCancel);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
