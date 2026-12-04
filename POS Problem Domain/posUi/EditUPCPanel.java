package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class EditUPCPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;

	/**
	 * Create the panel.
	 */
	public EditUPCPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblHeader = new JLabel("Edit UPC");
		lblHeader.setBounds(168, 45, 122, 36);
		add(lblHeader);
		
		JLabel lblNewLabel = new JLabel("UPC Code:");
		lblNewLabel.setBounds(80, 143, 66, 14);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(171, 143, 119, 14);
		add(textField);
		textField.setColumns(10);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button clicked");
				
				// get from text field
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnSave.setBounds(78, 227, 68, 16);
		add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnCancel.setBounds(196, 228, 68, 16);
		add(btnCancel);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
