package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JCheckBox;

public class EditPricePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Create the panel.
	 */
	public EditPricePanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Edit Price");
		lblNewLabel.setBounds(190, 63, 93, 23);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Price:");
		lblNewLabel_1.setBounds(74, 115, 60, 20);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Effective Date");
		lblNewLabel_2.setBounds(35, 146, 99, 17);
		add(lblNewLabel_2);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button clicked");
				
				// get from text field
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnSave.setBounds(95, 214, 68, 16);
		add(btnSave);
		
		textField = new JTextField();
		textField.setBounds(144, 119, 56, 14);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(144, 148, 56, 14);
		add(textField_1);
		textField_1.setColumns(10);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnCancel.setBounds(200, 215, 68, 16);
		add(btnCancel);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Promo Price");
		chckbxNewCheckBox.setEnabled(false);
		chckbxNewCheckBox.setBounds(148, 93, 98, 22);
		add(chckbxNewCheckBox);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}
}
