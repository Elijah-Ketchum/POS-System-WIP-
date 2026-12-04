package posUi;

import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EditStorePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtStoreName;

	/**
	 * Create the panel.
	 * @param currentFrame 
	 */
	public EditStorePanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		// JLabel - Store Edit
		JLabel lblNewLabel = new JLabel("Store Edit");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel.setBounds(185, 37, 80, 21);
		add(lblNewLabel);
		
		// JLabel - Store Name
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setBounds(51, 91, 80, 14);
		add(lblNewLabel_1);
		
		txtStoreName = new JTextField();
		txtStoreName.setText(theStore.getName());
		txtStoreName.setBounds(149, 90, 152, 17);
		add(txtStoreName);
		txtStoreName.setColumns(10);
		
		// JButton - Save
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Save\" Button clicked");
				
				theStore.setName(txtStoreName.getText());
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnSave.setBounds(91, 204, 88, 22);
		add(btnSave);
		
		// JButton - Cancel
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnCancel.setBounds(270, 204, 88, 22);
		add(btnCancel);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}
}
